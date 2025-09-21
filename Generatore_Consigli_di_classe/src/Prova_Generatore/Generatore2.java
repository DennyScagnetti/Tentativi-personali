package Prova_Generatore;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Vector;
import java.util.Arrays;
import java.util.Collections;

public class Generatore2 {
	public static String SC, CC;
	public static int verifica=0;
	public static Vector <String> classi = new Vector<String>();
	public static Vector <String> docenti1 = new Vector<String>();
	public static Vector <String> docenti2 = new Vector<String>();
	public static Vector <Vector<String>> copiaClassi = new Vector<Vector <String>>();
	public static Vector <Vector<String>> classiSelezionate = new Vector<>();
	public static Vector<String> intestazioni = new Vector<>(Arrays.asList("Lunedi", "Martedi","Mercoledi", "Giovedi", "Venerdi"));
	public static String home = System.getProperty("user.home");
	public static String percorso = home+ "\\Desktop\\";
	public static int conta = 0;
	public static int[] larghezza = {20, 22, 24, 23, 13};
	public static boolean memorizzaClassi() {
		String riga;
		try {
			FileReader f = new FileReader(percorso + "Classi.csv");
			BufferedReader fIN = new BufferedReader(f);

			riga = fIN.readLine();
			while(riga!=null){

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
		Path sorgente = Paths.get("C:\\Users\\Denny\\Desktop\\Classi.csv");
		Path destinazione = Paths.get("C:\\Users\\Denny\\Desktop\\"+nomeFile);
		try {
			Files.copy(sorgente, destinazione, StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			System.err.println("Errore nella copia: " + e.getMessage());
		}
	}
	public static void mescolaClassi() {
		Collections.shuffle(classi);

	}
	public static String selezionaClasse(int c) {
		return classi.elementAt(c);
	}
	public static void salvaClasseScelta(String classeScelta, Vector <String> docenti1) {
		
		boolean in=false;
		String riga;
		try {
			FileReader f = new FileReader(percorso + "Classi.csv");
			BufferedReader fIN = new BufferedReader(f);
			riga = fIN.readLine();
			do {

				if(riga.equals("") || riga==null)
					in=false;
				if(in) {
					docenti1.addElement(riga);
				}
				if(riga.equals(classeScelta))
					in=true;
				riga = fIN.readLine();
			}while(riga!=null);

			f.close();
		}
		catch (IOException var6) {
			System.out.println("Errore confronto");

		}
	}
	public static String confrontaClassi(String classeScelta) {
		boolean in, ubi;
		String riga;
		int i=0, j=0, k=0;
		
		for(i=0; i<classi.size();i++) {
			FileReader f ;
			BufferedReader fIN ;
			in=false; ubi=false;
			try {
				f = new FileReader(percorso + "Classi.csv");
				fIN = new BufferedReader(f);
				riga = fIN.readLine();
				do {
					if(riga.equals("") || riga==null)
						in=false;
					if(in) {
						docenti2.addElement(riga);
					}
					if(riga.equals(classi.elementAt(i)))
						in=true;
					riga = fIN.readLine();
				}while(riga!=null);
				fIN.close();
				f.close();
			}
			catch (IOException var6) {
				System.out.println("Errore confronto");

			}
			in=false;
		//	if(verifica==1) {System.out.println(docenti1);
		//	System.out.println(docenti2);
			//System.out.println(classi);
		//	}
			for(j=0;j<docenti1.size();j++) {
				for(k=0; k<docenti2.size();k++) {
					if(docenti1.elementAt(j).equals(docenti2.elementAt(k))) {
						//if(verifica==1) System.out.println("Ubiquità di "+ docenti1.elementAt(j));
						ubi=true;
						break;
					}
					if(ubi) break;
				}
			}
			if(ubi) {
				docenti2.removeAll(docenti2);
			}
			else {
				break;
			}

		}
		if(i==classi.size()) {
		//	if(verifica==1)	System.out.println("Questa non lo è "+ classi);

			return "";}
		else { 
		//	if(verifica==1)	System.out.println("Questa è un buona classe: "+classi.elementAt(i));
			return classi.elementAt(i);}

	}
	public static void cancellaClasse(String classeScelta, String classeConfrontata) {
		boolean in=true;
		String riga, nomeFile="copia_classi.csv";
		copiaFile(nomeFile);
		File A = new File (percorso + "copia_classi1.csv");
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

			classiSelezionate.add(new Vector<>(Arrays.asList(SC,CC)));
			docenti1.removeAll(docenti1);
			docenti2.removeAll(docenti2);
			classi.remove(SC);
			classi.remove(CC);
			SC="";
			CC="";
		}
		catch (IOException var6) {
			System.out.println("Errore confronto");

		}

	}
	
	public static void ottimizzazione() {	
		int k1=0,k2=0,k3=0,k4=0, stop=0,c=0;
		String trovate="", controllo="";
		Vector <String> appoggio;
		
		verifica=1;
		 docenti1.removeAllElements();
		 docenti2.removeAllElements();
		 classi.removeAllElements();
		for(k1=classiSelezionate.size()-1;k1>=0;k1--) {
			 for(k2=classiSelezionate.get(k1).size()-1;k2>=0;k2--){
				 trovate =classiSelezionate.get(k1).get(k2);
				 salvaClasseScelta(trovate, docenti1);
				 for(k3=0;k3<classiSelezionate.size();k3++) {
					 classi.removeAllElements();
					 classi.addAll(new Vector <>(classiSelezionate.get(k3)));
					 for(k4=0;k4<classiSelezionate.get(k3).size();k4++) {
						 controllo=confrontaClassi(trovate);
						 docenti2.removeAllElements();
						 if(!controllo.equals("")) {
							 classi.remove(controllo);
						 }
						 else break;
						 
					 }
					 if(classi.size()==0) {
						 System.out.println("Aggiungo a"+ classiSelezionate.get(k3)+" -->"+ trovate);
						 System.out.println("Rimuovo a"+ classiSelezionate.get(k1)+" -->"+ classiSelezionate.get(k1).get(k2));
						 appoggio= new Vector <>(classiSelezionate.get(k1));
						 
						 for(Vector <String> v1 : copiaClassi) {
								// System.out.println("Confronto "+ v1 +" "+ v2);
							if(v1.equals(appoggio)){
								c=1;
								//System.out.println("C=!!!!!!!!!!!!!!");
						 }
							}
						 
						if(c==0) { 
							copiaClassi.add(new Vector <>(classiSelezionate.get(k1)));
						 System.out.println(copiaClassi);
							classiSelezionate.get(k3).add(trovate);
						 classiSelezionate.get(k1).remove(k2);
						 if(classiSelezionate.get(k1).isEmpty())
							 classiSelezionate.remove(k1);
						 stop=1;
					 }}
					 if(stop==1)break;
				 c=0;}
				 if(stop==1)break;
				 docenti1.removeAllElements();
				 if(stop==1)break;}
			 if(stop==1)break; }
		if(k1==0) System.out.println("Non è ulteriormente migliorabile");
stop=0;
	}
	
	public static void riduciAttesa() {
		Vector <Vector <String>> giorno = new Vector <Vector <String>>();
		int attesa=0, aggiunta=0, l;
		String c1;
		boolean trovato=false;
		for(int g=0;g<5;g++) {
		for (int i=0; i<classiSelezionate.size();i++) {
			if(i%5==g) giorno.add(new Vector <>(classiSelezionate.get(i)));
		}
		for(int k=0;k<giorno.size();k++) {
			docenti1.removeAllElements();
			for(String c : giorno.get(k)) {
				salvaClasseScelta(c, docenti1);
			}
			int j;
			for(l=0;l<docenti1.size();l++) {
				c1=docenti1.get(l);
				
				
			for(j=0;j<giorno.size();j++) {
				if(j==k) continue;
				else {
					docenti2.removeAllElements();
					for(String c2 : giorno.get(j)) {
						salvaClasseScelta(c2, docenti2);
						
					}
						for(String c2 : docenti2) {
							if(c1.equals(c2)) {
								trovato=true;
								System.out.println(docenti1);
								System.out.println(docenti2);
								System.out.println("Trovata corrispondenza con "+c1 + giorno.get(k)+ giorno.get(j));
							}
						}
						if(trovato) {
							attesa+=aggiunta;
							aggiunta=0;
							trovato=false;
						}
						else aggiunta++;

					}
				
					}
			
			if(attesa>3) {
				System.out.println("Il giorno "+g+ " il docente "+c1+" attende "+ attesa);
				System.out.println("Mescolo per "+c1);
				Collections.shuffle(giorno);
				l=-1;
			}
			else {System.out.println(giorno);
			int m=0;
			for(int v=0; v<classiSelezionate.size();v++) {
				if(v%5==g) {classiSelezionate.setElementAt(giorno.get(m), v);
					m++;
				}
			}
			System.out.println("Il giorno "+g+ " il docente "+c1+" attende "+ attesa);}
			attesa=0;
			aggiunta=0;}
			
			//System.out.println("docenti1 di "+ giorno.get(k)+ " "+ docenti1 );
			
		}
		giorno.removeAllElements();}
	}
	public static boolean CopiaVuota() {
		Vector <String> classeRimasta = new Vector<String>();
		String riga="";
		boolean ret=false;

		try {
			File file = new File(percorso + "copia_classi1.csv");
			if (file.exists() && file.length() == 0) {
				ret=true;
			}else if(classi.size()<2 ){
				FileReader f = new FileReader(percorso + "copia_classi1.csv");
				BufferedReader fIN = new BufferedReader(f);
				riga = fIN.readLine();
				if(classi.size()==1) { 
					classeRimasta.add(classi.firstElement()); 
					classiSelezionate.add(classeRimasta);}
				ret=true;
				f.close();
				fIN.close();}
		}
		catch (IOException var6) {
			System.out.println("Errore controllo file "+ var6);

		}
		return ret;

	}
	public static void svuotaTutto() {
		classi.removeAllElements();
		docenti1.removeAllElements();
		docenti2.removeAllElements();
		classiSelezionate.removeAllElements();

	}
	public static void stampaIntestazioni() {
		for (int i = 0; i < intestazioni.size(); i++) {
			System.out.printf("%-" + larghezza[i] + "s",intestazioni.get(i));
		}
		System.out.println();
		for (int w : larghezza) {
			System.out.print("-".repeat(w));
		}
		System.out.print("----");
	}
	public static void stampaDati() {
		int k,j=5;
		for (int i = 0; i < classiSelezionate.size(); i++) {
			k=i%j;
			if(k==0) {
				System.out.println();
				System.out.printf("%-" + larghezza[i%5] + "s",classiSelezionate.get(i));
			}
			else {
				System.out.printf("%-" + larghezza[i%5] + "s",classiSelezionate.get(i));
			}

		}
	}
	public static void generaTXT() {
		String rigaFormattata, nomeFile=percorso+"consigli.txt";
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeFile))) {
		for (int i = 0; i < intestazioni.size(); i++) {
			 rigaFormattata = String.format("%-" + larghezza[i] + "s",intestazioni.get(i));
			 bw.write(rigaFormattata);
			
		}
		bw.newLine();
		for (int w : larghezza) {
			bw.write("-".repeat(w));
		}
		bw.write("----");
			int k,j=5;
			
			for (int i = 0; i < classiSelezionate.size(); i++) {
				k=i%j;
				if(k==0) {
					bw.newLine(); 
					 rigaFormattata = String.format("%-" + larghezza[i % 5] + "s", classiSelezionate.get(i));
					 bw.write(rigaFormattata);
				}
				else {
					rigaFormattata = String.format("%-" + larghezza[i%5] + "s",classiSelezionate.get(i));
					 bw.write(rigaFormattata);
				}

			}
       System.out.println("Ho generato con successo il file "+nomeFile);
		} catch (IOException e) {
            e.printStackTrace();
        }
	}
	
	public static void generaCSV() {
		String nomeFile=percorso+"consigli.csv";
		try (PrintWriter pw = new PrintWriter(nomeFile)) {
		for (int i = 0; i < intestazioni.size(); i++) {
			 pw.write(intestazioni.get(i)+",");
		}
		pw.println();
			int k,j=5;
			
			for (int i = 0; i < classiSelezionate.size(); i++) {
				k=i%j;
				if(k==0) {
					pw.println();
					 pw.write(classiSelezionate.get(i)+",");
				}
				else {
					 pw.write(classiSelezionate.get(i)+",");
				}

			}
       System.out.println("Ho generato con successo il file "+nomeFile);
		} catch (IOException e) {
            e.printStackTrace();
        }
	}	public static void cancellaCopia() {}
	public static void main(String[] args) {
		boolean ricomincia, riprova=false;
		String risposta="";
		 BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		do {
			ricomincia=false;
			memorizzaClassi();
			copiaFile("copia_classi1.csv");
			mescolaClassi();
			while(!CopiaVuota()) {
				SC=selezionaClasse(0);
				salvaClasseScelta(SC,docenti1);
				CC=confrontaClassi(SC);
				if(CC.equals("") && !CopiaVuota()) {ricomincia=true; svuotaTutto(); break;}
				cancellaClasse(SC,CC);
			}
		}while(ricomincia);
		do {
		stampaIntestazioni();
		stampaDati();
		do {
			riprova=false;
		System.out.println();
		System.out.println("Vuoi provare a ottimizzarlo? S/N");
		try {
			risposta = br.readLine();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(risposta.equals("S") || risposta.equals("s")) {
			docenti1.removeAll(docenti1);
			docenti2.removeAll(docenti2);
			classi.removeAllElements();
			ottimizzazione();
			ricomincia=true;
			
		}
		else if(risposta.equals("N") || risposta.equals("n"))ricomincia=false;
		else riprova=true;
		}while(riprova);
		} while(ricomincia);
		
		do {
			stampaIntestazioni();
			stampaDati();
			do {
				riprova=false;
			System.out.println();
			System.out.println("Vuoi provare a ridurre l'attesa dei docenti? S/N");
			try {
				risposta = br.readLine();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(risposta.equals("S") || risposta.equals("s")) {
				docenti1.removeAll(docenti1);
				docenti2.removeAll(docenti2);
				classi.removeAllElements();
				riduciAttesa();
				ricomincia=true;
				
			}
			else if(risposta.equals("N") || risposta.equals("n"))ricomincia=false;
			else riprova=true;
			}while(riprova);
			} while(ricomincia);
		
			File A = new File (percorso + "copia_classi1.csv");
			A.delete();
	//	generaCSV();
		generaTXT();
	}
}
