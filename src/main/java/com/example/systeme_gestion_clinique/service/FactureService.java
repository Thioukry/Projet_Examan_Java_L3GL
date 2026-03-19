
package com.example.systeme_gestion_clinique.service;

import com.example.systeme_gestion_clinique.model.Facture;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

public class FactureService {
    public void genererFacturePDF(Facture f) {
        if (f == null || f.getConsultation() == null) {
            System.err.println("ERREUR : Impossible de générer le PDF, la consultation est manquante dans l'objet Facture.");
            return;
        }
        try {
            String path = "Facture_Patient_" + f.getConsultation().getPatient().getNom() + ".pdf";
            PdfWriter writer = new PdfWriter(path);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("--- FACTURE CLINIQUE MÉDICALE ---").setBold());
            document.add(new Paragraph("Date : " + f.getConsultation().getRendezVous().getDateHeure()));
            document.add(new Paragraph("Patient : " + f.getConsultation().getPatient().getNom() + " " + f.getConsultation().getPatient().getPrenom()));
            document.add(new Paragraph("Médecin : Dr. " + f.getConsultation().getMedecin().getNom()));
            document.add(new Paragraph("---------------------------------"));
            document.add(new Paragraph("Diagnostic : " + f.getConsultation().getDiagnostic()));
            document.add(new Paragraph("Montant payé : " + f.getMontant() + " FCFA"));
            document.add(new Paragraph("Mode de paiement : " + f.getModePaiement()));

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ;
    }
}