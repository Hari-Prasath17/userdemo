package interface_3;

public class PrintableTest {
	public static void main(String[] args) {
		 Printable doc = new Document();
	        Printable img = new ImageFile();
	        
	        doc.print();  
	        img.print();   
	}

}
