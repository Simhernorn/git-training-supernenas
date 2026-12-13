package git-training-supernenas;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.FileReader;
class Info {
    public Info() {
    }

    public void mostrarInfo(){
        System.out.println("la información de la matriz está implementada en un \n"+
        "identario único que se define por la excelencia de la gramatica española \n"+
        "bucando un equilibrio entre la burundanga y la sustancia psicoactiva");
    }

    public void mostrarInfo2(){
        System.out.println("si este mensaje se muestra quiere decir que tienes muy mala suerte en tu vida");
    }

    public void mostrarREADME(){
        File readmeFile = new File("README.md");
        try (BufferedReader br = new BufferedReader(new FileReader(readmeFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo README.md: " + e.getMessage());
        }
    }
}