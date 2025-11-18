package srcc;

//GestionUtilisateurs.java
import java.io.*;
import java.util.*;

public class GestionUtilisateurs {
 private List<Utilisateur> utilisateurs;

 // 12) Constructor without params
 public GestionUtilisateurs() {
     this.utilisateurs = new ArrayList<>();
 }

 // 13) ajouterUtilisateur
 public void ajouterUtilisateur(Utilisateur utilisateur) {
     if (utilisateur != null) {
         utilisateurs.add(utilisateur);
     }
 }

 // 14) trierUtilisateurs (by nom via Comparable)
 public void trierUtilisateurs() {
     Collections.sort(utilisateurs);
 }

 // 15) afficherUtilisateurs
 public void afficherUtilisateurs() {
     for (Utilisateur u : utilisateurs) {
         System.out.println(u.toString());
     }
 }

 // 16) sauvegarderDansFichier (serialize list)
 public void sauvegarderDansFichier(String nomFichier) {
     try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
         oos.writeObject(utilisateurs);
         System.out.println("Sauvegarde réussie dans : " + nomFichier);
     } catch (IOException e) {
         System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
     }
 }

 // 16) chargerDepuisFichier (deserialize list)
 @SuppressWarnings("unchecked")
 public void chargerDepuisFichier(String nomFichier) {
     File f = new File(nomFichier);
     if (!f.exists()) {
         System.out.println("Fichier non trouvé, initialisation d'une nouvelle liste.");
         this.utilisateurs = new ArrayList<>();
         return;
     }
     try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFichier))) {
         Object obj = ois.readObject();
         if (obj instanceof List) {
             this.utilisateurs = (List<Utilisateur>) obj;
             System.out.println("Chargement réussi depuis : " + nomFichier);
         } else {
             System.err.println("Contenu du fichier invalide.");
             this.utilisateurs = new ArrayList<>();
         }
     } catch (IOException | ClassNotFoundException e) {
         System.err.println("Erreur lors du chargement : " + e.getMessage());
         this.utilisateurs = new ArrayList<>();
     }
 }

 // helper to get internal list (if needed)
 public List<Utilisateur> getUtilisateurs() {
     return utilisateurs;
 }
}
