package musicTheoryHelper;
import java.util.*;


public class musicTheoryHelper {

	public static void main(String[] args) {
		
		String thing;
		
		List<String> orderOfSharps = new ArrayList<>();
		orderOfSharps.add("G");
		orderOfSharps.add("D");
		orderOfSharps.add("A");
		orderOfSharps.add("E");
		orderOfSharps.add("B");
		orderOfSharps.add("F#");
		orderOfSharps.add("C#");
		
		List<String> orderOfFlats = new ArrayList<>();
		orderOfFlats.add("F");
		orderOfFlats.add("Bb");
		orderOfFlats.add("Eb");
		orderOfFlats.add("Ab");
		orderOfFlats.add("Db");
		orderOfFlats.add("Gb");
		orderOfFlats.add("Cb");
		
		
		String part1 = "bruh";
		String part2 = "bruh";
		String part3 = "bruh";
		
		String letterOrder;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("What scale are you trying to identify?");
		
		thing = scanner.nextLine();
		System.out.println("Your scale is:");
		
        int splitIndex = thing.indexOf(' '); // Find the index of '_'

        if (splitIndex != -1) {
            part1 = thing.substring(0, splitIndex);
            part2 = thing.substring(splitIndex + 1);
            part3 = thing.substring(0,1);
            
            
        }
        
        if(part2.equals("Major")) {
            switch (part1) {
            
            case "A":
                letterOrder = "A B C# D E F# G# A ";
                System.out.println(letterOrder);
                break;
                
            case "Ab":
                letterOrder = "Ab Bb C Db Eb F G Ab ";
                System.out.println(letterOrder);
                break;
                
            case "Bb":
            	letterOrder = "Bb C D Eb F G A Bb ";
            	System.out.println(letterOrder);
            	break;
                
            case "B":
            	letterOrder = "B C# D# E F# G# A# B";
            	System.out.println(letterOrder);
                break;
                
            case "Cb":
            	letterOrder = "Cb Db Eb Fb Gb Ab Bb Cb ";
            	System.out.println(letterOrder);
                break;
                
            case "C":
            	letterOrder = "C D E F G A B C ";
            	System.out.println(letterOrder);
                break;
                
            case "C#":
            	letterOrder = "C# D# E# F# G# A# B# C# ";
            	System.out.println(letterOrder);
                break;
                
            case "Db":
            	letterOrder = "Db Eb F Gb Ab Bb C Db ";
            	System.out.println(letterOrder);
                break;
                
            case "D":
            	letterOrder = "D E F# G A B C# D";
            	System.out.println(letterOrder);
                break;
                
            case "E":
            	letterOrder = "E F# G# A B C# D# E";
            	System.out.println(letterOrder);
                break;
                
            case "Eb":
            	letterOrder = "Eb F  G  Ab Bb C  D  Eb ";
            	System.out.println(letterOrder);
                break;
                
            case "F":
            	letterOrder = "F  G  A  Bb  C  D  E  F  ";
            	System.out.println(letterOrder);
                break;
                
            case "F#":
            	letterOrder = "F#  G#  A#  B  C#  D#  E#  F#  ";
            	System.out.println(letterOrder);
            	break;
                
            case "G":
            	letterOrder = "G  A  B  C  D  E  F#  G  ";
            	System.out.println(letterOrder);
                break;
                
            case "Gb":
            	letterOrder = "Gb Ab Bb Cb Dd Eb F  Gb ";
            	System.out.println(letterOrder);
                break;
                
            }
           }// if end
        
        //////////////////////////////////////////////////////////////
        
        if(part2.equals("Natural Minor")) {
            
            switch (part1) {
            
            case "A":
                letterOrder = "A B C D E F G A ";
                System.out.println(letterOrder);
                break;
                
            case "E":
                letterOrder = "E F# G A B C D E";
                System.out.println(letterOrder);
                break;
                
            case "B":
            	letterOrder = "B C# D E F# G A B ";
            	System.out.println(letterOrder);
            	break;
                
            case "F#":
            	letterOrder = "F# G# A B C# D E F#";
            	System.out.println(letterOrder);
                break;
                
            case "C#":
            	letterOrder = "C# D# E F# G# A B C#";
            	System.out.println(letterOrder);
                break;
                
            case "G#":
            	letterOrder = "G# A# B C# D# E F# G#";
            	System.out.println(letterOrder);
                break;
                
            case "Eb":
            	letterOrder = "Eb F Gb Ab Bb Cb Db Eb";
            	System.out.println(letterOrder);
                break;
                
            case "D#":
            	letterOrder = "D# E# F# G# A# B C# D#";
            	System.out.println(letterOrder);
                break;
                
            case "Bb":
            	letterOrder = "Bb C Db Eb F Gb Ab Bb";
            	System.out.println(letterOrder);
                break;
                
            case "F":
            	letterOrder = "F G Ab Bb C Db Eb F";
            	System.out.println(letterOrder);
                break;
                
            case "C":
            	letterOrder = "C D Eb F G Ab Bb C";
            	System.out.println(letterOrder);
                break;
                
            case "G":
            	letterOrder = "G A Bb C D Eb F G";
            	System.out.println(letterOrder);
            	break;
                
            case "D":
            	letterOrder = "D E F G A Bb C D";
            	System.out.println(letterOrder);
                break;
                
            }
           }// if end
 
        //////////////////////////////////////////////////////////////

        if(part2.equals("Harmonic Minor")) {
            
                switch (part1) {
                
                case "A":
                    letterOrder = "A B C D E F G# A ";
                    System.out.println(letterOrder);
                    break;
                    
                case "E":
                    letterOrder = "E F# G A B C D# E";
                    System.out.println(letterOrder);
                    break;
                    
                case "B":
                	letterOrder = "B C# D E F# G A# B ";
                	System.out.println(letterOrder);
                	break;
                    
                case "F#":
                	letterOrder = "F# G# A B C# D E# F#";
                	System.out.println(letterOrder);
                    break;
                    
                case "C#":
                	letterOrder = "C# D# E F# G# A B# C#";
                	System.out.println(letterOrder);
                    break;
                    
                case "G#":
                	letterOrder = "G# A# B C# D# E Fx G#";
                	System.out.println(letterOrder);
                    break;
                    
                case "Eb":
                	letterOrder = "Eb F Gb Ab Bb Cb D Eb";
                	System.out.println(letterOrder);
                    break;
                    
                case "D#":
                	letterOrder = "D# E# F# G# A# B Cx D#";
                	System.out.println(letterOrder);
                    break;
                    
                case "Bb":
                	letterOrder = "Bb C Db Eb F Gb A Bb";
                	System.out.println(letterOrder);
                    break;
                    
                case "F":
                	letterOrder = "F G Ab Bb C Db E F";
                	System.out.println(letterOrder);
                    break;
                    
                case "C":
                	letterOrder = "C D Eb F G Ab B C";
                	System.out.println(letterOrder);
                    break;
                    
                case "G":
                	letterOrder = "G A Bb C D Eb F# G";
                	System.out.println(letterOrder);
                	break;
                    
                case "D":
                	letterOrder = "D E F G A Bb C# D";
                	System.out.println(letterOrder);
                    break;
                    
                }
               }// if end
        
	////////////////////////////////////////////////////////////////////////////////////
	
        if(part2.equals("Melodic Minor")) {
            
            switch (part1) {
            
            case "A":
                letterOrder = "A B C D E F# G# A G F";
                System.out.println(letterOrder);
                break;
                
            case "E":
                letterOrder = "E F# G A B C# D# E D C";
                System.out.println(letterOrder);
                break;
                
            case "B":
            	letterOrder = "B C# D E F# G# A# B ";
            	System.out.println(letterOrder);
            	break;
                
            case "F#":
            	letterOrder = "F# G# A B C# D# E# F# E D";
            	System.out.println(letterOrder);
                break;
                
            case "C#":
            	letterOrder = "C# D# E F# G# A# B# C# B A";
            	System.out.println(letterOrder);
                break;
                
            case "G#":
            	letterOrder = "G# A# B C# D# E# Fx G# F# E";
            	System.out.println(letterOrder);
                break;
                
            case "Eb":
            	letterOrder = "Eb F Gb Ab Bb C D Eb Db Cb";
            	System.out.println(letterOrder);
                break;
                
            case "D#":
            	letterOrder = "D# E# F# G# A# B# Cx D# C# B";
            	System.out.println(letterOrder);
                break;
                
            case "Bb":
            	letterOrder = "Bb C Db Eb F G A Bb Ab Gb";
            	System.out.println(letterOrder);
                break;
                
            case "F":
            	letterOrder = "F G Ab Bb C D E F Eb Db";
            	System.out.println(letterOrder);
                break;
                
            case "C":
            	letterOrder = "C D Eb F G A B C Bb Ab";
            	System.out.println(letterOrder);
                break;
                
            case "G":
            	letterOrder = "G A Bb C D E F# G F Eb";
            	System.out.println(letterOrder);
            	break;
                
            case "D":
            	letterOrder = "D E F G A B C# D C Bb";
            	System.out.println(letterOrder);
                break;
                
            }
           }// if end
	
	
	
	
	
	}// Main End
        
        
        
        
 
    }

