using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Front_Login.Models;
using Microsoft.AspNetCore.Mvc;
using Newtonsoft.Json;

namespace Front_Login.Controllers
{
    public class UsuariosController : Controller
    {
        private readonly HttpClient _httpClient;
        private string Url_API_Usuario = "http://localhost:8080/usuario";
        private string Url_API_Rol = "http://localhost:8080/api/roles";

        public UsuariosController()
        {
            _httpClient = new HttpClient();
        }

        // GET: Listado de Usuarios
        public async Task<IActionResult> Index()
        {
            var usuarios = await GetUsuariosAsync();
            return View(usuarios);
        }

        // Obtener todos los usuarios
        public async Task<List<Usuario>> GetUsuariosAsync()
        {
            List<Usuario> usuarios = new List<Usuario>();

            try
            {
                HttpResponseMessage response = await _httpClient.GetAsync(Url_API_Usuario);

                if (response.IsSuccessStatusCode)
                {
                    string json = await response.Content.ReadAsStringAsync();
                    usuarios = JsonConvert.DeserializeObject<List<Usuario>>(json);
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine($"Error: {ex.Message}");
            }

            return usuarios;
        }

        // Obtener roles para el dropdown
        public async Task<List<Roles>> ObtenerRoles()
        {
            List<Roles> roles = new List<Roles>();

            try
            {
                HttpResponseMessage response = await _httpClient.GetAsync(Url_API_Rol);
                if (response.IsSuccessStatusCode)
                {
                    string json = await response.Content.ReadAsStringAsync();
                    roles = JsonConvert.DeserializeObject<List<Roles>>(json);
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine($"Error: {ex.Message}");
            }
            return roles;
        }

        // GET: Formulario de registro
        public async Task<IActionResult> Create()
        {
            ViewBag.Roles = await ObtenerRoles();
            return View();
        }

        // POST: Registrar nuevo usuario
        [HttpPost]
        public async Task<IActionResult> Create(Usuario usuario)
        {
            if (usuario == null)
            {
                ViewBag.Error = "Los datos no pueden ser vacíos";
                ViewBag.Roles = await ObtenerRoles();
                return View();
            }

            try
            {
                // Asignar estado por defecto si no viene del formulario
                if (string.IsNullOrEmpty(usuario.Estado))
                {
                    usuario.Estado = "Activo";
                }

                // Preparar el objeto para enviar al API según el modelo
                var usuarioRequest = new
                {
                    idUsuario = usuario.IdUsuario,
                    nombreUsuario = usuario.NombreUsuario,
                    apellidoUsuario = usuario.ApellidosUsuario,
                    emailUsuario = usuario.EmailUsuario,
                    userUsuario = usuario.UserUsuario,
                    estadoUsuario = usuario.Estado,
                    fkIdRol = new
                    {
                        idRol = usuario.FkIdRol?.IdRol
                    }
                };

                var json = JsonConvert.SerializeObject(usuarioRequest);
                var content = new StringContent(json, Encoding.UTF8, "application/json");

                HttpResponseMessage response = await _httpClient.PostAsync(Url_API_Usuario, content);

                if (response.IsSuccessStatusCode)
                {
                    TempData["Exito"] = "Usuario registrado exitosamente";
                    return RedirectToAction("Index");
                }
                else
                {
                    string errorContent = await response.Content.ReadAsStringAsync();
                    ViewBag.Error = $"Error al registrar el usuario: {errorContent}";
                }
            }
            catch (Exception ex)
            {
                ViewBag.Error = $"Error: {ex.Message}";
            }

            ViewBag.Roles = await ObtenerRoles();
            return View(usuario);
        }

        // GET: Formulario de edición
        public async Task<IActionResult> Edit(int id)
        {
            var usuario = await GetUsuarioByIdAsync(id);
            if (usuario == null)
            {
                return NotFound();
            }

            ViewBag.Roles = await ObtenerRoles();
            return View(usuario);
        }

        // POST: Actualizar usuario
        [HttpPost]
        public async Task<IActionResult> Edit(int id, Usuario usuario)
        {
            if (id != usuario.IdUsuario)
            {
                return BadRequest();
            }

            try
            {
                // Preparar el objeto para enviar al API según el modelo
                var usuarioRequest = new
                {
                    idUsuario = usuario.IdUsuario,
                    nombreUsuario = usuario.NombreUsuario,
                    apellidoUsuario = usuario.ApellidosUsuario,
                    emailUsuario = usuario.EmailUsuario,
                    userUsuario = usuario.UserUsuario,
                    estadoUsuario = usuario.Estado,
                    fkIdRol = new
                    {
                        idRol = usuario.FkIdRol?.IdRol
                    }
                };

                var json = JsonConvert.SerializeObject(usuarioRequest);
                var content = new StringContent(json, Encoding.UTF8, "application/json");

                HttpResponseMessage response = await _httpClient.PutAsync($"{Url_API_Usuario}/{id}", content);

                if (response.IsSuccessStatusCode)
                {
                    TempData["Exito"] = "Usuario actualizado exitosamente";
                    return RedirectToAction("Index");
                }
                else
                {
                    string errorContent = await response.Content.ReadAsStringAsync();
                    ViewBag.Error = $"Error al actualizar el usuario: {errorContent}";
                }
            }
            catch (Exception ex)
            {
                ViewBag.Error = $"Error: {ex.Message}";
            }

            ViewBag.Roles = await ObtenerRoles();
            return View(usuario);
        }

        // GET: Mostrar formulario de confirmación de eliminación
        public async Task<IActionResult> Delete(int id)
        {
            var usuario = await GetUsuarioByIdAsync(id);
            if (usuario == null)
            {
                return NotFound();
            }
            return View(usuario);
        }

        // POST: Ejecutar la eliminación
        [HttpPost, ActionName("Delete")]
        public async Task<IActionResult> DeleteConfirmed(int id)
        {
            try
            {
                HttpResponseMessage response = await _httpClient.DeleteAsync($"{Url_API_Usuario}/{id}");

                if (response.IsSuccessStatusCode)
                {
                    TempData["Exito"] = "Usuario eliminado exitosamente";
                }
                else
                {
                    TempData["Error"] = "Error al eliminar el usuario";
                }
            }
            catch (Exception ex)
            {
                TempData["Error"] = $"Error: {ex.Message}";
            }

            return RedirectToAction("Index");
        }

        // Obtener usuario por ID
        private async Task<Usuario> GetUsuarioByIdAsync(int id)
        {
            try
            {
                HttpResponseMessage response = await _httpClient.GetAsync($"{Url_API_Usuario}/{id}");
                if (response.IsSuccessStatusCode)
                {
                    string json = await response.Content.ReadAsStringAsync();
                    return JsonConvert.DeserializeObject<Usuario>(json);
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine($"Error: {ex.Message}");
            }
            return null;
        }
    }
}

