package de.lmu.bio.ifi;

import java.util.Arrays;
import java.util.HashMap;
import java.util.stream.Collectors;

public class playing_with_longs {

    //tells if there is something set start with nothing set
    long isSet = 0L;
    //tells if its white (0) or black (1), start with all white
    long players = 0L;

    private void addAPoint(boolean player, int x, int y){
        long mask = 1L <<  y*8 + x;
        isSet += mask;
        if(player) {
            players *= mask;
        }
    }

    public static String getBinary(long numb){
        //taken from
        // https://stackoverflow.com/questions/10401263/howto-print-long-in-binary
        StringBuilder help = new StringBuilder();
        for(int i = 0; i < Long.numberOfLeadingZeros((long)numb); i++) {
            help.append('0');
        }
        return help.append(Long.toBinaryString((long)numb)).toString();
    }

    public static boolean[][] toBooleanArray(long numb){
        boolean[][] arr = new boolean[8][8];
        String help = getBinary(numb);
        for(int i = 0; i < 64; i++){
            if(help.charAt(63-i) == '1'){
                arr[i/8][i%8] = true;
            }
        }
        return arr;
    }

    public static void printBool(boolean[][] bool){
        System.out.println(
                Arrays.stream(bool)
                        .map(Arrays::toString)
                        .collect(Collectors.joining("\n"))
        );
    }

    public static void main(String[] args){

//        playing_with_longs hi = new playing_with_longs();
//        System.out.println(playing_with_longs.getBinary(hi.isSet));
//        hi.addAPoint(false,0,0);
//        hi.addAPoint(false,0,1);
//        hi.addAPoint(false,1,1);
//        System.out.println(playing_with_longs.getBinary(hi.players));
//        printBool(toBooleanArray(hi.players));
//        long moin = 1L << 42;
//        System.out.println(moin);

//        HashMap<Integer,Long> col = new HashMap<>();
//        col.put(0,128L);
//        for(int i = 1;i < 8;i++){
//            long j = col.get(i-1);
//            col.put(i,(1L<<i*9) + j);
//        }
//        System.out.println(col);

        System.out.println(Othello.getBinary(67108927));
        System.out.println(Othello.getBinary(134217854));
    }

    /* might be usefull:
    	highestOneBit(long i)
    	reverse(long i)
    	rotateLeft(long i, int distance)

     */
}
