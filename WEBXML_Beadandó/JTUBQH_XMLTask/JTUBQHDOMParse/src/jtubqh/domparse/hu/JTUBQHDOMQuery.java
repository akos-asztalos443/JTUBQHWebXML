package jtubqh.domparse.hu;

import java.io.File;
import java.io.IOException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class JTUBQHDOMQuery {

    public static void main(String[] args) throws ParserConfigurationException, IOException, SAXException {
        File xmlFile = new File("JTUBQH_XMLTask/JTUBQHDOMParse/JTUBQHXML.xml");
        if (!xmlFile.exists()) {
            xmlFile = new File("JTUBQHDOMParse/JTUBQHXML.xml");
        }
        if (!xmlFile.exists()) {
            xmlFile = new File("JTUBQHXML.xml");
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = factory.newDocumentBuilder();
        Document doc = dBuilder.parse(xmlFile);
        doc.getDocumentElement().normalize();

        System.out.println("Gyökér elem: " + doc.getDocumentElement().getNodeName() + "\n");

        // 1. Lekérdezés: 43 000 Ft-nál drágább parfümök listázása
        System.out.println("1. Azok a parfümök, amelyeknek az alapára 43 000 Ft-nál magasabb:\n");
        NodeList parfumList = doc.getElementsByTagName("Parfum");
        for (int i = 0; i < parfumList.getLength(); i++) {
            Node nNode = parfumList.item(i);
            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                int ar = Integer.parseInt(elem.getElementsByTagName("AlaparFt").item(0).getTextContent().trim());
                if (ar > 43000) {
                    String pkod = elem.getAttribute("PKod");
                    String nev = elem.getElementsByTagName("Nev").item(0).getTextContent();
                    String koncentracio = elem.getElementsByTagName("Koncentracio").item(0).getTextContent();
                    System.out.println("Parfüm ID: " + pkod);
                    System.out.println("Név: " + nev);
                    System.out.println("Koncentráció: " + koncentracio);
                    System.out.println("Alapár (Ft): " + ar + "\n");
                }
            }
        }

        // 2. Lekérdezés: dekant üvegek, amelyekben legalább 5.0 ml maradék van
        System.out.println("2. Azok a dekant üvegek, amelyekben legalább 5.0 ml maradék van:\n");
        NodeList dekantList = doc.getElementsByTagName("DekantUveg");
        for (int i = 0; i < dekantList.getLength(); i++) {
            Node nNode = dekantList.item(i);
            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                double maradek = Double.parseDouble(elem.getElementsByTagName("MaradekMl").item(0).getTextContent().trim());
                if (maradek >= 5.0) {
                    String dkod = elem.getAttribute("DKod");
                    String pkod = elem.getAttribute("P_D");
                    String batch = elem.getElementsByTagName("BatchKod").item(0).getTextContent();
                    String ar = elem.getElementsByTagName("ArFt").item(0).getTextContent();
                    System.out.println("Dekant ID: " + dkod);
                    System.out.println("Parfüm FK ID: " + pkod);
                    System.out.println("Batch kód: " + batch);
                    System.out.println("Maradék (ml): " + maradek);
                    System.out.println("Ár (Ft): " + ar + "\n");
                }
            }
        }

        // 3. Lekérdezés: azok a gyűjtők, akik Miskolc városában laknak
        System.out.println("3. Azok a gyűjtők, akik Miskolc városában laknak:\n");
        NodeList gyujtoList = doc.getElementsByTagName("Gyujto");
        for (int i = 0; i < gyujtoList.getLength(); i++) {
            Node nNode = gyujtoList.item(i);
            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                Element cimElem = (Element) elem.getElementsByTagName("Cim").item(0);
                String varos = cimElem.getElementsByTagName("Varos").item(0).getTextContent().trim();
                if ("Miskolc".equalsIgnoreCase(varos)) {
                    String gykod = elem.getAttribute("GyKod");
                    String nev = elem.getElementsByTagName("TeljesNev").item(0).getTextContent();
                    String utca = cimElem.getElementsByTagName("UtcaHazszam").item(0).getTextContent();
                    System.out.println("Gyűjtő ID: " + gykod);
                    System.out.println("Teljes név: " + nev);
                    System.out.println("Város: " + varos);
                    System.out.println("Utca, házszám: " + utca + "\n");
                }
            }
        }

        // 4. Lekérdezés: természetes eredetű illatjegyek listázása
        System.out.println("4. Természetes eredetű illatjegyek:\n");
        NodeList ijList = doc.getElementsByTagName("Illatjegy");
        for (int i = 0; i < ijList.getLength(); i++) {
            Node nNode = ijList.item(i);
            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                String termeszetes = elem.getElementsByTagName("TermeszetesE").item(0).getTextContent().trim();
                if ("true".equalsIgnoreCase(termeszetes)) {
                    String ijkod = elem.getAttribute("IJKod");
                    String nev = elem.getElementsByTagName("Nev").item(0).getTextContent();
                    String csalad = elem.getElementsByTagName("Csalad").item(0).getTextContent();
                    String intenzitas = elem.getElementsByTagName("Intenzitas").item(0).getTextContent();
                    System.out.println("Illatjegy ID: " + ijkod);
                    System.out.println("Név: " + nev);
                    System.out.println("Család: " + csalad);
                    System.out.println("Intenzitás: " + intenzitas + "\n");
                }
            }
        }
    }
}