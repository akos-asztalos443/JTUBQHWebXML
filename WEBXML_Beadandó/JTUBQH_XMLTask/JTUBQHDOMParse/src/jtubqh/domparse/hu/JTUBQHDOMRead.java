package jtubqh.domparse.hu;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class JTUBQHDOMRead {

    public static void main(String[] args) throws ParserConfigurationException, IOException, SAXException {
        // Bemeneti XML fájl megnyitása
        File xmlFile = new File("JTUBQH_XMLTask/JTUBQHDOMParse/JTUBQHXML.xml");
        if (!xmlFile.exists()) {
            xmlFile = new File("JTUBQHDOMParse/JTUBQHXML.xml");
        }
        if (!xmlFile.exists()) {
            xmlFile = new File("JTUBQHXML.xml");
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = factory.newDocumentBuilder();

        // XML dokumentum beolvasása és normalizálása
        Document doc = dBuilder.parse(xmlFile);
        doc.getDocumentElement().normalize();

        StringBuilder output = new StringBuilder();
        output.append("Gyökér elem: ").append(doc.getDocumentElement().getNodeName()).append("\n");

        // 1. Márkák beolvasása és blokk formában összegyűjtése
        NodeList markaList = doc.getElementsByTagName("Marka");
        for (int i = 0; i < markaList.getLength(); i++) {
            Node nNode = markaList.item(i);
            output.append("\nAktuális elem: ").append(nNode.getNodeName()).append("\n");

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                String mkod = elem.getAttribute("MKod");
                String nev = elem.getElementsByTagName("Nev").item(0).getTextContent();
                String orszag = elem.getElementsByTagName("Orszag").item(0).getTextContent();
                String alapitas = elem.getElementsByTagName("AlapitasEve").item(0).getTextContent();
                String szegmens = elem.getElementsByTagName("Szegmens").item(0).getTextContent();

                output.append("Márka ID: ").append(mkod).append("\n");
                output.append("Név: ").append(nev).append("\n");
                output.append("Származási ország: ").append(orszag).append("\n");
                output.append("Alapítás éve: ").append(alapitas).append("\n");
                output.append("Szegmens: ").append(szegmens).append("\n");
            }
        }

        // 2. Illatjegyek beolvasása
        NodeList ijList = doc.getElementsByTagName("Illatjegy");
        for (int i = 0; i < ijList.getLength(); i++) {
            Node nNode = ijList.item(i);
            output.append("\nAktuális elem: ").append(nNode.getNodeName()).append("\n");

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                String ijkod = elem.getAttribute("IJKod");
                String nev = elem.getElementsByTagName("Nev").item(0).getTextContent();
                String csalad = elem.getElementsByTagName("Csalad").item(0).getTextContent();
                String intenzitas = elem.getElementsByTagName("Intenzitas").item(0).getTextContent();
                String termeszetes = elem.getElementsByTagName("TermeszetesE").item(0).getTextContent();

                output.append("Illatjegy ID: ").append(ijkod).append("\n");
                output.append("Név: ").append(nev).append("\n");
                output.append("Család: ").append(csalad).append("\n");
                output.append("Intenzitás: ").append(intenzitas).append("\n");
                output.append("Természetes-e: ").append(termeszetes).append("\n");
            }
        }

        // 3. Parfümök beolvasása (többszörös Akkord elemekkel)
        NodeList parfumList = doc.getElementsByTagName("Parfum");
        for (int i = 0; i < parfumList.getLength(); i++) {
            Node nNode = parfumList.item(i);
            output.append("\nAktuális elem: ").append(nNode.getNodeName()).append("\n");

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                String pkod = elem.getAttribute("PKod");
                String m_p = elem.getAttribute("M_P");
                String nev = elem.getElementsByTagName("Nev").item(0).getTextContent();
                String koncentracio = elem.getElementsByTagName("Koncentracio").item(0).getTextContent();
                String ev = elem.getElementsByTagName("MegjelenesEve").item(0).getTextContent();
                String ar = elem.getElementsByTagName("AlaparFt").item(0).getTextContent();

                // Többszörös Akkord elemek összefűzése
                NodeList akkordList = elem.getElementsByTagName("Akkord");
                String akkordok = "";
                for (int j = 0; j < akkordList.getLength(); j++) {
                    if (j == akkordList.getLength() - 1) {
                        akkordok += akkordList.item(j).getTextContent();
                    } else {
                        akkordok += akkordList.item(j).getTextContent() + ", ";
                    }
                }

                output.append("Parfüm ID: ").append(pkod).append("\n");
                output.append("Márka FK ID: ").append(m_p).append("\n");
                output.append("Név: ").append(nev).append("\n");
                output.append("Koncentráció: ").append(koncentracio).append("\n");
                output.append("Megjelenés éve: ").append(ev).append("\n");
                output.append("Alapár (Ft): ").append(ar).append("\n");
                output.append("Akkordok: ").append(akkordok).append("\n");
            }
        }

        // 4. Gyűjtők beolvasása (összetett Cim és többszörös KapcsolatEmail)
        NodeList gyujtoList = doc.getElementsByTagName("Gyujto");
        for (int i = 0; i < gyujtoList.getLength(); i++) {
            Node nNode = gyujtoList.item(i);
            output.append("\nAktuális elem: ").append(nNode.getNodeName()).append("\n");

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                String gykod = elem.getAttribute("GyKod");
                String nev = elem.getElementsByTagName("TeljesNev").item(0).getTextContent();

                Element cimElem = (Element) elem.getElementsByTagName("Cim").item(0);
                String irsz = cimElem.getElementsByTagName("Iranyitoszam").item(0).getTextContent();
                String varos = cimElem.getElementsByTagName("Varos").item(0).getTextContent();
                String utca = cimElem.getElementsByTagName("UtcaHazszam").item(0).getTextContent();
                String cim = irsz + " " + varos + ", " + utca;

                NodeList emailList = elem.getElementsByTagName("KapcsolatEmail");
                String emailek = "";
                for (int j = 0; j < emailList.getLength(); j++) {
                    if (j == emailList.getLength() - 1) {
                        emailek += emailList.item(j).getTextContent();
                    } else {
                        emailek += emailList.item(j).getTextContent() + ", ";
                    }
                }

                output.append("Gyűjtő ID: ").append(gykod).append("\n");
                output.append("Teljes név: ").append(nev).append("\n");
                output.append("Cím: ").append(cim).append("\n");
                output.append("E-mailek: ").append(emailek).append("\n");
            }
        }

        // 5. Gyűjtői profilok beolvasása
        NodeList profilList = doc.getElementsByTagName("GyujtoiProfil");
        for (int i = 0; i < profilList.getLength(); i++) {
            Node nNode = profilList.item(i);
            output.append("\nAktuális elem: ").append(nNode.getNodeName()).append("\n");

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                String prkod = elem.getAttribute("PrKod");
                String gy_pr = elem.getAttribute("Gy_Pr");
                String kedvenc = elem.getElementsByTagName("KedvencAkkord").item(0).getTextContent();
                String heti = elem.getElementsByTagName("HetiFujasszam").item(0).getTextContent();
                String evszak = elem.getElementsByTagName("PreferaltEvszak").item(0).getTextContent();
                String csere = elem.getElementsByTagName("DekantcsereNyitott").item(0).getTextContent();

                output.append("Profil ID: ").append(prkod).append("\n");
                output.append("Gyűjtő FK ID: ").append(gy_pr).append("\n");
                output.append("Kedvenc akkord: ").append(kedvenc).append("\n");
                output.append("Heti fújásszám: ").append(heti).append("\n");
                output.append("Preferált évszak: ").append(evszak).append("\n");
                output.append("Dekantcserére nyitott: ").append(csere).append("\n");
            }
        }

        // 6. Dekant üvegek beolvasása (összetett Kiszereles elem)
        NodeList dekantList = doc.getElementsByTagName("DekantUveg");
        for (int i = 0; i < dekantList.getLength(); i++) {
            Node nNode = dekantList.item(i);
            output.append("\nAktuális elem: ").append(nNode.getNodeName()).append("\n");

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                String dkod = elem.getAttribute("DKod");
                String p_d = elem.getAttribute("P_D");
                String gy_d = elem.getAttribute("Gy_D");
                String batch = elem.getElementsByTagName("BatchKod").item(0).getTextContent();

                Element kiszElem = (Element) elem.getElementsByTagName("Kiszereles").item(0);
                String ml = kiszElem.getElementsByTagName("UrtartalomMl").item(0).getTextContent();
                String porlaszto = kiszElem.getElementsByTagName("PorlasztoTipus").item(0).getTextContent();

                String maradek = elem.getElementsByTagName("MaradekMl").item(0).getTextContent();
                String ar = elem.getElementsByTagName("ArFt").item(0).getTextContent();

                output.append("Dekant ID: ").append(dkod).append("\n");
                output.append("Parfüm FK ID: ").append(p_d).append("\n");
                output.append("Gyűjtő FK ID: ").append(gy_d).append("\n");
                output.append("Batch kód: ").append(batch).append("\n");
                output.append("Kiszerelés: ").append(ml).append(" ml (").append(porlaszto).append(")\n");
                output.append("Maradék (ml): ").append(maradek).append("\n");
                output.append("Ár (Ft): ").append(ar).append("\n");
            }
        }

        // 7. IllatjegyKapcsolat (M:N) bejegyzések beolvasása
        NodeList kapcsList = doc.getElementsByTagName("IllatjegyKapcsolat");
        for (int i = 0; i < kapcsList.getLength(); i++) {
            Node nNode = kapcsList.item(i);
            output.append("\nAktuális elem: ").append(nNode.getNodeName()).append("\n");

            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element elem = (Element) nNode;
                String p_ijk = elem.getAttribute("P_IJK");
                String ij_ijk = elem.getAttribute("IJ_IJK");
                String szint = elem.getElementsByTagName("PiramisSzint").item(0).getTextContent();
                String dom = elem.getElementsByTagName("DominanciaSzazalek").item(0).getTextContent();

                output.append("Parfüm FK ID: ").append(p_ijk).append("\n");
                output.append("Illatjegy FK ID: ").append(ij_ijk).append("\n");
                output.append("Piramis szint: ").append(szint).append("\n");
                output.append("Dominancia (%): ").append(dom).append("\n");
            }
        }

        // Kiírás konzolra
        System.out.println(output.toString());

        // Kiírás mentése fájlba
        try (PrintWriter pw = new PrintWriter(new FileWriter("JTUBQH_DOMRead_output.txt"))) {
            pw.print(output.toString());
        }
    }
}