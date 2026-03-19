
package com.example.systeme_gestion_clinique.util;

import com.example.systeme_gestion_clinique.model.Facture;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;

public class PdfGenerator {

    public static void generateFacturePDF(Facture facture) {
        try {
            // Nom du fichier
            String fileName = "Facture_" + facture.getId() + ".txt"; // PDF simplifié en texte

            PrintWriter writer = new PrintWriter(new FileWriter(fileName));

            writer.println("---------- CLINIQUE MEDICALE XYZ ----------");
            writer.println("FACTURE");
            writer.println("Patient : " + facture.getPatient());
            writer.println("Date : " + facture.getDateFacture().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            writer.println("-------------------------------------------");
            writer.println("Montant total : " + facture.getMontant() + " F CFA");
            writer.println("-------------------------------------------");
            writer.println("Merci pour votre confiance !");

            writer.close();

            System.out.println("Facture générée : " + fileName);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}