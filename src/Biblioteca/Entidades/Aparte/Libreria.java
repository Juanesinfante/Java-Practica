package Biblioteca.Entidades.Aparte;

import Biblioteca.Entidades.Materials.Materiales;
import Biblioteca.Entidades.Users.Usuario;
import Biblioteca.Excepciones.ExcesoMaterialesPrestadosException;
import Biblioteca.Excepciones.MaterialNoDisponibleException;

import java.util.*;

public class Libreria {

    private List<Usuario> libraryUserList = new ArrayList<>();
    private List<Materiales> libraryMaterialsList = new ArrayList<>();
    private List<Prestamos> libraryLoanList = new ArrayList<>();
    private String libraryName;

    private int nextLoanId = 1; //Se usa para saber cual ID es el que va siguiente en la lista de prestamos


    public Libreria(String libraryName) {
        this.libraryName = libraryName;
    }

    public List<Usuario> getLibraryUserList() {
        return Collections.unmodifiableList(libraryUserList);
    }

    public List<Materiales> getLibraryMaterialsList() {
        return Collections.unmodifiableList(libraryMaterialsList);
    }

    public List<Prestamos> getLibraryLoanList() {
        return Collections.unmodifiableList(libraryLoanList);
    }

    public String getLibraryName() {
        return libraryName;
    }

    public void addLoan(Materiales material, Usuario user) throws MaterialNoDisponibleException, ExcesoMaterialesPrestadosException {
        try {
            user.askMaterial(material);
            Prestamos prestamo = new Prestamos(nextLoanId, material, user);
            System.out.println("Prestamo Exitoso");
            System.out.println("Se ha prestado el material: " + material.getTittleMaterial() + "a: " + user.getName() );
            System.out.println("Tiene que devolver el material el dia: " + prestamo.getReturnDay());
            libraryLoanList.add(prestamo);
            nextLoanId++;
        } catch (MaterialNoDisponibleException e) {
            throw new MaterialNoDisponibleException("El material no esta disponible" + e.getMessage());
        } catch (ExcesoMaterialesPrestadosException e) {
            throw new ExcesoMaterialesPrestadosException("El usuario no puede pedir mas material prestado "+
                    e.getMessage());
        }

    }
    public void removeLoan(int idLoan) {
        /*
         * Iterator permite recorrer la lista y eliminar un elemento
         * de forma segura mientras estamos recorriéndola.
         */
        Iterator<Prestamos> iterator = libraryLoanList.iterator();

        /*
         * hasNext() pregunta si todavía quedan elementos
         * por recorrer en la lista.
         */
        while (iterator.hasNext()) {

            /*
             * next() obtiene el siguiente préstamo de la lista.
             */
            Prestamos prestamo = iterator.next();

            /*
             * Comparamos el ID del préstamo actual con el ID
             * que queremos eliminar.
             */
            if (prestamo.getIdLoan() == idLoan) {
                /*
                 * remove() elimina de la lista el elemento que
                 * acabamos de obtener mediante next().
                 */
                iterator.remove();

                /*
                 * Como ya encontramos y eliminamos el préstamo,
                 * no necesitamos seguir recorriendo la lista.
                 */
                return;
            }
        }
    }

    public void notifyUpcomingDueDate(Usuario user, String message) {
        user.receiveLoanReminder(message);
    }

    public void addUserToLibrary(Usuario user){
        libraryUserList.add(user);
    }

    public void addMaterial(Materiales materialToAdd){
        libraryMaterialsList.add(materialToAdd);
    }

}

