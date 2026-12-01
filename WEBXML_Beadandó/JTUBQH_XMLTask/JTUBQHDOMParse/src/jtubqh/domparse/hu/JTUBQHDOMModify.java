package jtubqh.domparse.hu;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class JTUBQHDOMModify {

    public static void main(String[] args) {
        try {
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

            // 1. Módosítás: DekantUveg maradék ml értékének frissítése (7.5 -> 6.0)
            NodeList dekantList = doc.getElementsByTagName("DekantUveg");
            for (int i = 0; i < dekantList.getLength(); i++) {
                Node dNode = dekantList.item(i);
                if (dNode.getNodeType() == Node.ELEMENT_NODE) {
                    NodeList childList = dNode.getChildNodes();
                    for (int j = 0; j < childList.getLength(); j++) {
                        Node child = childList.item(j);
                        if (child.getNodeType() == Node.ELEMENT_NODE && "MaradekMl".equals(child.getNodeName())) {
                            if ("7.5".equals(child.getTextContent().trim())) {
                                child.setTextContent("6.0");
                            }
                        }
                    }
                }
            }

            // 2. Módosítás: GyujtoiProfil attribútum módosítása (Gy_Pr="gy1" -> "gy2")
            NodeList profilList = doc.getElementsByTagName("GyujtoiProfil");
            if (profilList.getLength() > 0) {
                Node profil = profilList.item(0);
                NamedNodeMap attr = profil.getAttributes();
                Node gyPrAttr = attr.getNamedItem("Gy_Pr");
                if (gyPrAttr != null) {
                    gyPrAttr.setTextContent("gy2");
                }
            }

            // 3. Módosítás: Új Akkord elem hozzáadása az első parfümhöz
            NodeList parfumList = doc.getElementsByTagName("Parfum");
            if (parfumList.getLength() > 0) {
                Element elsoParfum = (Element) parfumList.item(0);
                Element ujAkkord = doc.createElement("Akkord");
                ujAkkord.setTextContent("Fűszeres");
                elsoParfum.appendChild(ujAkkord);
            }

            // 4. Módosítás: GyujtoiProfil elemek eltávolítása a gyökér alól (visszafelé lépegetve)
            Node root = doc.getDocumentElement();
            NodeList rootChildren = root.getChildNodes();
            for (int count = rootChildren.getLength() - 1; count >= 0; count--) {
                Node node = rootChildren.item(count);
                if ("GyujtoiProfil".equals(node.getNodeName())) {
                    root.removeChild(node);
                }
            }

            // Módosított XML kiírása konzolra
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);

            System.out.println("-----Módosított XML Fájl-----");
            StreamResult consoleResult = new StreamResult(System.out);
            transformer.transform(source, consoleResult);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}