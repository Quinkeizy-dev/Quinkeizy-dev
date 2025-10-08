/*package Area;

public class ArrayExample {
	   public static void main(String[] args) {
	
      int[] age = {12, 4, 5, 2, 5};
    
      for (int i = 0; i < 5; ++i) {
   	         System.out.println("Element at index " + i +": " + age[i]);
     }	   }
	
    }*/
    

/*package Area;
    public class ArrayExample{
        public static void main(String[] args) {
            int[] age ={12,4,5,2,5};
            int i=0;
            while(i<5){
                System.out.println("Element at index " + i +": " + age[i]);
                i+=1;
            }
        }
    }*/
     
    package Area;
    public class ArrayExample{
        public static void main(String[] args) {
            int[] age ={12,4,5,2,5};
            int i=0;
            do{
                System.out.println("Element at index " + i +": " + age[i]);
                i+=1;
            }
            while(i<5);
        }
    }