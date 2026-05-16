package micropolisj;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.Reader;
import java.io.StringReader;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;

import org.junit.jupiter.api.Test;

class XMLHelperTest {

    @Test
    void skipToEndElementSkipsNestedStructure() throws Exception {
        XMLStreamReader xsr = XMLInputFactory.newInstance()
                .createXMLStreamReader(new StringReader("<root><a><b/></a><c/></root>"));

        xsr.nextTag(); // <root>
        XML_Helper.skipToEndElement(xsr);

        assertEquals(XMLStreamConstants.END_ELEMENT, xsr.getEventType());
        assertEquals("root", xsr.getLocalName());
    }

    @Test
    void readElementTextReadsAllTextFromNestedContent() throws Exception {
        XMLStreamReader xsr = XMLInputFactory.newInstance()
                .createXMLStreamReader(new StringReader("<root>ab<child>cd</child>ef</root>"));

        xsr.nextTag(); // <root>
        Reader reader = XML_Helper.readElementText(xsr);

        char[] buffer = new char[2];
        StringBuilder result = new StringBuilder();
        int read;
        while ((read = reader.read(buffer, 0, buffer.length)) != -1) {
            result.append(buffer, 0, read);
        }

        assertEquals("abcdef", result.toString());
    }

    @Test
    void closeConsumesRemainingNestedTags() throws Exception {
        XMLStreamReader xsr = XMLInputFactory.newInstance()
                .createXMLStreamReader(new StringReader("<doc><root><a>text</a></root><after/></doc>"));

        xsr.nextTag(); // <doc>
        xsr.nextTag(); // <root>
        Reader reader = XML_Helper.readElementText(xsr);
        reader.close();

        xsr.nextTag();
        assertEquals(XMLStreamConstants.START_ELEMENT, xsr.getEventType());
        assertEquals("after", xsr.getLocalName());
    }
}
