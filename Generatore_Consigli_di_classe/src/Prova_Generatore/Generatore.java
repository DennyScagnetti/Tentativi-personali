package Prova_Generatore;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Vector;
import java.util.Arrays;
import java.util.Collections;

public class Generatore {
	public static String SC, CC;
	public static Vector <String> classi = new Vector<String>();
	//public static Vector <String> docenti1 = new Vector<String>();
	//public static Vector <String> docenti2 = new Vector<String>();
	public static Vector <Vector<String>> docenti = new Vector<>();
	public static Vector <Vector<String>> classiSelezionate = new Vector<>();
	public static String percorso = "C:\\Users\\Denny\\Desktop\\";

	public static boolean memorizzaClassi() {
		String riga;
		try {
			FileReader f = new FileReader(percorso + "Classi.txt");
			BufferedReader fIN = new BufferedReader(f);

			riga = fIN.readLine();
			while(riga!=null){

				System.out.println(riga);
				if(!riga.equals("")) {
					if(Character.isDigit(riga.charAt(0))) {
						classi.add(riga);
					}}
				riga = fIN.readLine();
			}

			f.close();
			return true;
		}
		catch (IOException var6) {
			System.out.println("Errore lettura");
			return false;
		}
	}
	public static void copiaFile(String nomeFile) {
		Path sorgente = Paths.get("C:\\Users\\Denny\\Desktop\\Classi.txt");
		Path destinazione = Paths.get("C:\\Users\\Denny\\Desktop\\"+nomeFile);
		try {
			Files.copy(sorgente, destinazione, StandardCopyOption.REPLACE_EXISTING);
			System.out.println("File copiato con successo.");
		} catch (IOException e) {
			System.err.println("Errore nella copia: " + e.getMessage());
		}
	}
	public static void mescolaClassi() {
		Collections.shuffle(classi);

	}
	public static String selezionaClasse() {
		return classi.firstElement();
	}
	public static void salvaClasseScelta(String classeScelta) {
		boolean in=false;
		Vector <String> temp = new Vector<String>();
		String riga;
		try {
			FileReader f = new FileReader(percorso + "Classi.txt");
			BufferedReader fIN = new BufferedReader(f);
			System.out.println("Seleziona Classe"+ classeScelta);
			riga = fIN.readLine();
			do {

				if(riga.equals("") || riga==null)
					in=false;
				if(in) {
					temp.add(riga);
				}
				if(riga.equals(classeScelta))
					in=true;
				riga = fIN.readLine();
			}while(riga!=null);
			docenti.addFirst(new Vector<>(temp));
			f.close();
		}
		catch (IOException var6) {
			System.out.println("Errore confronto");

		}
	}
	public static Vector<String> confrontaClassi(String classeScelta) {
		boolean pos, stop=false, inizio=true, no_cont=false, rem=false;
		int in=0;
		String riga;
		int i;
		Vector <String> temp = new Vector<String>();
		Vector <String> temp1 = new Vector<String>();
		Vector <String> ret = new Vector<String>();
		for(i=1; i<classi.size();i++) {
			pos=false;
			stop=false;
			try {
				FileReader f = new FileReader(percorso + "Classi.txt");
				BufferedReader fIN = new BufferedReader(f);
				riga = fIN.readLine();
				System.out.println("Confronto "+ classi.elementAt(i));
				do {
					System.out.println("Leggo "+ riga);
					if( riga==null || riga.equals("")|| inizio) {
						inizio=false;
						if(riga==null || in==5) stop=true;
						pos=false;
						if(temp.size()!=0 && in<5) {
							System.out.println("Aggiungo temp="+ temp);
							temp1=temp;
							docenti.addElement(temp1);
							System.out.println("Aggiunto "+ docenti);
							temp.removeAllElements();
						}
						if(in>0&& !no_cont&& in<5) {
							no_cont=true;
							System.out.println("Controllo ubiquità tra "+ classeScelta +" e "+classi.elementAt(i));
							System.out.println("Controllo "+ docenti + "con size = "+ docenti.size());
							for(int j=0;j<docenti.size();j++) {
								System.out.println("Controllo "+ docenti.get(j)+ "con j ="+j);
								for(int k=0; k<docenti.get(j).size();k++) {
									System.out.println("Controllo "+ docenti.get(k)+ "con k ="+k);
									String v = docenti.get(j).get(k);
									for (int w = j; w < docenti.size(); w++) {
										System.out.println("Controllo "+ docenti.get(w)+ "con w ="+w);
										int lStart = (w == j) ? k + 1 : 0;
										for (int l = lStart; l < docenti.get(w).size(); l++) {
							                if (v.equals(docenti.get(w).get(l))) {
							                	System.out.println("Rimuovo "+ docenti.get(w)+" perchè "+v + " = "+docenti.get(w).get(l));
							                	temp1.removeAllElements();
							                	System.out.println(docenti);
							                	rem=true;
							                	break;
							                }
							            }
										if(rem) break;
									}
									if(rem) break;
								}
								if(rem) break;
							}
						}
					}
					System.out.println("pos ="+pos + "in = "+in+"stop="+stop);
			if(pos && in>0 && in<5 && !stop) {
				System.out.println("Inserisco "+ riga);
				temp.add(riga);
			}
			if(!stop && riga.equals(classi.elementAt(i))) {
				pos=true;
				no_cont=false;
				in++;
			}
			riga = fIN.readLine();
		}while(!stop);

		f.close();
	}
	catch (IOException var6) {
		System.out.println("Errore confronto");

	}
	pos=false;
	

	if(in>4)
		break;
}
return ret;

}
	//da cambiare
public static void cancellaClasse(String classeScelta, String classeConfrontata) {
	boolean in=true;
	String riga, nomeFile="copia_classi1.txt";
	copiaFile(nomeFile);
	File A = new File (percorso + "copia_classi.txt");
	File B = new File (percorso + nomeFile);

	try {
		FileReader fA = new FileReader(A);
		FileWriter fB = new FileWriter(B);
		BufferedReader fIN = new BufferedReader(fA);
		BufferedWriter fOUT = new BufferedWriter(fB);
		riga = fIN.readLine();
		do {
			if(riga.equals(classeScelta) || riga.equals(classeConfrontata))
				in=false;
			if(in) {
				System.out.println("Scrivo "+riga);
				fOUT.write(riga);
				fOUT.newLine();
			}
			if(riga.equals(""))
				in=true;
			riga = fIN.readLine();
		}while(riga!=null);
		fOUT.close();
		fB.close();
		fIN.close();
		fA.close();
		A.delete();
		B.renameTo(A);
		docenti.removeAllElements();
		classi.remove(SC);
		classi.remove(CC);
		classiSelezionate.add(new Vector<>(Arrays.asList(SC,CC)));
		SC="";
		CC="";
	}
	catch (IOException var6) {
		System.out.println("Errore confronto");

	}

}
public static boolean CopiaVuota() {

	String riga;
	boolean ret=false;
	try {
		FileReader f = new FileReader(percorso + "copia_classi.txt");
		BufferedReader fIN = new BufferedReader(f);
		riga = fIN.readLine();
		if(riga==null || riga.equals("")) {ret=true; 
		System.out.println("file vuoto");}
		f.close();
	}
	catch (IOException var6) {
		System.out.println("Errore controllo file");
	}
	return ret;

}
/*PER STAMPARE---------------------------*/
public static void stampaRiga(Vector<String> riga, int[] larghezza) {
	for (int i = 0; i < riga.size(); i++) {
		System.out.printf("%-" + larghezza[i] + "s", riga.get(i));
	}
	System.out.println();
}
public static void stampaSeparatore(int[] larghezza) {
	for (int w : larghezza) {
		System.out.print("-".repeat(w));
	}
	System.out.println();
}
public static void stampaDati() {
	System.out.println("Tabella coppie estratte ");
	Vector<String> intestazioni = new Vector<>(Arrays.asList("Lunedì", "Martedì","Mercoledì"));
	int[] larghezza = {10, 15, 3};

	// Stampa intestazione
	stampaRiga(intestazioni, larghezza);
	stampaSeparatore(larghezza);

	// Stampa dati
	for (Vector<String> riga : classiSelezionate) {
		stampaRiga(riga, larghezza);
	}
}

/*PER STAMPARE---------------------------*/
public static void main(String[] args) {

	// TODO Auto-generated method stub
	Vector <String> classiScelte = new Vector<String>();
	memorizzaClassi();
	mescolaClassi();
	copiaFile("copia_classi.txt");
	//while(!CopiaVuota()) {
		System.out.println("INIZIO TUTTO___________");
		classiScelte.addFirst(selezionaClasse());
		salvaClasseScelta(classiScelte.firstElement());
		classiScelte.addAll(confrontaClassi(classiScelte.firstElement()));

		System.out.println(CC);
		System.out.println("Docenti :"+ docenti);
		cancellaClasse(SC,CC);
		System.out.println("FINISCO TUTTO___________");
//	}
	System.out.println(classiSelezionate);
	stampaDati();
}


}
