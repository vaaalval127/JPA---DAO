package run;

import entities.Autor;
import entities.Categoria;
import entities.Libro;
import service.dao.MyDao;
import service.interfaces.iCRUD;

import java.util.List;

public class Main {

    public static final iCRUD dao = new MyDao();

    // ---------- AUTOR ----------
    public static void insertarAutor() {
        Autor a = new Autor();
        a.setNombre("Gabriel García Márquez");
        a.setNacionalidad("Mexicana");
        dao.insert(a);

        Autor r = new Autor();
        r.setNombre("Rubén Darío");
        r.setNacionalidad("Nicaragüense");
        dao.insert(r);
    }

    public static void listarAutores() {
        System.out.println("\nRegistros Almacenados (Autores):");
        List<Autor> autores = dao.getAll("autores.All", Autor.class);
        autores.forEach(au -> System.out.println(au.getId() + " - " + au.getNombre()));
    }

    public static void editarAutor() {
        Autor a = dao.findById(1, Autor.class);
        if (a != null) {
            a.setNacionalidad("Colombiana");
            dao.update(a);
        } else {
            System.out.println("Autor id=1 no encontrado para editar.");
        }
    }

    public static void eliminarAutor() {
        Autor a = dao.findById(2, Autor.class);
        if (a != null) {
            dao.delete(a);
        } else {
            System.out.println("Autor id=2 no encontrado para eliminar.");
        }
    }

    // ---------- CATEGORIA ----------
    public static void insertarCategoria() {
        Categoria c1 = new Categoria();
        c1.setNombre("Novela");
        dao.insert(c1);

        Categoria c2 = new Categoria();
        c2.setNombre("Poesía");
        dao.insert(c2);
    }

    public static void listarCategorias() {
        System.out.println("\nRegistros Almacenados (Categorías):");
        List<Categoria> categorias = dao.getAll("categorias.All", Categoria.class);
        categorias.forEach(c -> System.out.println(c.getId() + " - " + c.getNombre()));
    }

    public static void editarCategoria() {
        Categoria c = dao.findById(1, Categoria.class);
        if (c != null) {
            c.setNombre("Narrativa");
            dao.update(c);
        } else {
            System.out.println("Categoría id=1 no encontrada para editar.");
        }
    }

    public static void eliminarCategoria() {
        Categoria c = dao.findById(2, Categoria.class);
        if (c != null) {
            dao.delete(c);
        } else {
            System.out.println("Categoría id=2 no encontrada para eliminar.");
        }
    }

    // ---------- LIBRO ----------
    public static void insertarLibro() {
        Autor a1 = dao.findById(1, Autor.class);
        Categoria cat1 = dao.findById(1, Categoria.class);
        if (a1 == null || cat1 == null) {
            System.out.println("No se puede insertar l1: faltan Autor id=1 o Categoria id=1.");
        } else {
            Libro l1 = new Libro();
            l1.setTitulo("Cien años de soledad");
            l1.setAñoPub(1967);              // Si tu entidad usa setAnioPub, cámbialo aquí
            l1.setAutor(a1);
            l1.setCategoria(cat1);
            dao.insert(l1);
        }

        Autor a2 = dao.findById(2, Autor.class);
        Categoria cat2 = dao.findById(2, Categoria.class);
        if (a2 == null || cat2 == null) {
            System.out.println("No se puede insertar l2: faltan Autor id=2 o Categoria id=2.");
        } else {
            Libro l2 = new Libro();
            l2.setTitulo("Azul...");
            l2.setAñoPub(1888);              // idem nota anterior
            l2.setAutor(a2);
            l2.setCategoria(cat2);
            dao.insert(l2);
        }
    }

    public static void listarLibros() {
        System.out.println("\nRegistros Almacenados (Libros):");
        List<Libro> libros = dao.getAll("libros.All", Libro.class);
        libros.forEach(l -> System.out.println(
                l.getId() + " - " + l.getTitulo()
        ));
    }

    public static void editarLibro() {
        Libro l = dao.findById(1, Libro.class);
        if (l != null) {
            l.setTitulo("Cien años de soledad (Edición revisada)");
            l.setAñoPub(1968);               // o setAnioPub(1968)
            dao.update(l);
        } else {
            System.out.println("Libro id=1 no encontrado para editar.");
        }
    }

    public static void eliminarLibro() {
        Libro l = dao.findById(2, Libro.class);
        if (l != null) {
            dao.delete(l);
        } else {
            System.out.println("Libro id=2 no encontrado para eliminar.");
        }
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        // Autor
        insertarAutor();
        listarAutores();
        editarAutor();
        listarAutores();
        eliminarAutor();
        listarAutores();

        // Categoria
        insertarCategoria();
        listarCategorias();
        editarCategoria();
        listarCategorias();
        eliminarCategoria();
        listarCategorias();

        // Libro
        insertarLibro();
        listarLibros();
        editarLibro();
        listarLibros();
        eliminarLibro();
        listarLibros();
    }
}
