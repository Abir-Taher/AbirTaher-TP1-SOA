package CinemaXMLApp;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathFactory;
import java.io.File;

public class CinemaXMLApp {

    public static void main(String[] args) {
        String xmlPath = "C://Users/ABIR/tpsoa/TP1.SOA/src/films.xml";
        String xsdPath = "C://Users/ABIR/tpsoa/TP1.SOA/src/films.xsd";

        // 1️⃣ Validation XML/XSD
        if (validateXMLSchema(xsdPath, xmlPath)) {
            System.out.println("Validation réussie : le fichier XML est conforme au XSD.\n");

            // 2️⃣ XPath Queries
            performXPathQueries(xmlPath);
        } else {
            System.out.println("Validation échouée : le fichier XML n'est pas conforme au XSD.");
        }
    }

    // Méthode de validation
    public static boolean validateXMLSchema(String xsdPath, String xmlPath) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File(xsdPath));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new File(xmlPath)));
            return true;
        } catch (Exception e) {
            System.out.println("Erreur de validation : " + e.getMessage());
            return false;
        }
    }

    // Méthode de requêtes XPath
    public static void performXPathQueries(String xmlPath) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(xmlPath));

            XPathFactory xPathFactory = XPathFactory.newInstance();
            XPath xpath = xPathFactory.newXPath();

            // 1. Tous les titres de films
            XPathExpression exprTitles = xpath.compile("//Film/Titre/text()");
            NodeList titles = (NodeList) exprTitles.evaluate(doc, XPathConstants.NODESET);
            System.out.println("Titres de films :");
            for (int i = 0; i < titles.getLength(); i++) {
                System.out.println("- " + titles.item(i).getNodeValue());
            }

            // 2. Utilisateurs ayant F1 comme film préféré
            XPathExpression exprUsers = xpath.compile("//Utilisateur[FilmsPref/FilmRef='F1']/Nom/text()");
            NodeList users = (NodeList) exprUsers.evaluate(doc, XPathConstants.NODESET);
            System.out.println("\nUtilisateurs ayant 'F1' comme film préféré :");
            for (int i = 0; i < users.getLength(); i++) {
                System.out.println("- " + users.item(i).getNodeValue());
            }

            // 3. Acteurs d'Inception
            XPathExpression exprActors = xpath.compile("//Film[Titre='Inception']/Acteurs/Acteur/Nom/text()");
            NodeList actors = (NodeList) exprActors.evaluate(doc, XPathConstants.NODESET);
            System.out.println("\nActeurs du film Inception :");
            for (int i = 0; i < actors.getLength(); i++) {
                System.out.println("- " + actors.item(i).getNodeValue());
            }

        } catch (Exception e) {
            System.out.println("Erreur XPath : " + e.getMessage());
        }
    }
}
