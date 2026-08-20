package Biblioteca.Entidades.Aparte;

import Biblioteca.Entidades.Materials.Materiales;
import Biblioteca.Entidades.Users.Usuario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Libreria {

    private List<Usuario> libraryUserList = new ArrayList<>();
    private List<Materiales>libraryMaterialsList = new ArrayList<>();
    private String libraryName;

    public Libreria(String libraryName) {
        this.libraryName = libraryName;
    }

    public List<Usuario> getLibraryUserList() {
        return Collections.unmodifiableList(libraryUserList);
    }

    public List<Materiales> getLibraryMaterialsList() {
        return Collections.unmodifiableList(libraryMaterialsList);
    }

    public String getLibraryName() {
        return libraryName;
    }

    private void modifyUser(Usuario userModify){
        for (int i= 0 ; i < libraryUserList.size() ; i++) {
            if(libraryUserList.get(i).getIdUser() == userModify.getIdUser()){
                Scanner sc = new Scanner(System.in);
                System.out.print("Ingrese nuevo nombre del usuario: ");
                String newEstName = sc.nextLine();

            }
        }
    }
}

