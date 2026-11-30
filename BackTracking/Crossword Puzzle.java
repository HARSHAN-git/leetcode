//https://www.hackerrank.com/challenges/crossword-puzzle/problem
//bro you are in for one hell of a ride,brace yourself
/*the sample test case is wrong in this question dont get fooled
eg:ICELAND;MEXICO;PANAMA;ALMATY
++++++I+++
++MEXICO++
++++++E+++
++++++L+++
+++PANAMA+
++++++N+L+
++++++D+M+
++++++++A+
++++++++T+
++++++++Y+
you may see that the words "IC" from ICELAND are coming from "IC" in "MEXICO" and 
then the remaining "ELAND" going down,for god's sake who plays puzzle like that
just think this like a normal cross word where you place either horizontally or vertically
rather than placing it in a L-shape or T-shape that is shown in the sample test
/*
Now lets get into the actuall logic for this question
step1:find the starting index of the slot, i or j depeding on the placement of '--' either vertically or
    horizontally,we are going to find '-' which is j and another '-' which is j+1 same for i also
    now treat this as two cases sperately using (if condition)
step2:okay since we found the slot lets break out of the loop and store the values in the slot
    in a temp "",cause some words may be placed in it which intersects with our current word
    or it may be "-", we are going to do this for every word in the word list
step3:verify wheather the curr word can be placed in the slot ,this is the most important step
    using the isOk() fun
    #conditions:
        1.the length of the temp and the curr word should be same
        2.either the temp should be "-" for the letter in the word to be placed
        3.or the letters in the temp should allign with the letters in the word with respect to idx
step4:if possible: 
    1.fill the words in the original array using the fillin() fun either horizontally or vertically
    using the symbol '-' or '|' as a reference
    2.reduce the number of words to be placed as it acts as a target,if its 0 then return success(puzzel solved ,all words placed)
    3.after placing call the actual fun (fill()) to again perform step1 from the index where it is left off
    4.now time for bactracking,undo the word you placed by calling the fillin() fun and replacing the words
    you placed with the temp intitial temp string(now you get the idea of why we stored the initial state of the board right),
    yeah its to undo the change we did to check for other possibilites
    #this is basically skiping the word instead of placing it,even tho it can be placed
*/

import java.util.*;

public class rough {
    static boolean success=false;
    //to check if the word can be placed in the slot
    public static boolean isOk(String temp,String word){
        //it operates under the condition that the length of temp and word are equal
        for(int i=0;i<temp.length();i++){
            char c1=temp.charAt(i);
            char c2=word.charAt(i);
            if(c1!='-' && c1!=c2){
                return false;
            }
        }
        return true;
    }
    //to place the word in the slot ,this fun is used to undo the change too
    public static void fillin(char[][] board,String word,int i,int j,char symbol){
        if(symbol=='-'){ //if the word is to be placed horizontally
            for(int x=j;x<j+word.length();x++){
                board[i][x]=word.charAt(x-j);
            }
        }
        else if(symbol=='|'){//if the word is to be placed vertically
            for(int x=i;x<i+word.length();x++){
                board[x][j]=word.charAt(x-i);
            }           
        }
    }
    //actual recursive function for bactracking
    public static void fill(int starti,char[][] board,String[] wordlist,boolean[] visited,int wordsleft){
        if(wordsleft==0){ //all words are placed / puzzle solved
            success=true;
            return;
        }
        //lets find the slot, wheather it may be horizontal or vertical
        int i=0,j=0; //we use these pointers to track were we are in the board for pretty much everything
        //we need a flag to know we have found a slot
        int found=0;//0->not found,1->vertical slot found,2->horizontal slot found
        //find the index of the slot
        for(i=starti;i<10;i++){ //we dont have to check the previous rows (slight optimization)
            for(j=0;j<10;j++){ //if we start from the last j then the every other row is started from that column so we dont want that
                //check if there is a horizontal slot
                if(j+1<10 && board[i][j]!='+' && board[i][j+1]=='-'){ //here '+' is for words going downwards checking the next space '-' to place a word in the slot
                    found=2;
                    break;
                }
                //check if there is a vertical slot
                else if(i+1<10 && board[i][j]!='+' && board[i+1][j]=='-'){
                    found=1;
                    break;
                }
            }
            if(found!=0) break; //we found a slot ,lets proceed to place the words in the respective direction
        }
        //if we found a horizontal slot
        if(found==2){
            String temp=""; //to store the initial slot values
            for(int x=j;x<10 && board[i][x]!='+';x++){
                temp+=board[i][x];
            }
            for(int x=0;x<wordlist.length;x++){
                //if the word is not already placed and the word and the slot size are equal and if its possible to place the word in the slot such that the previous words placed there alligns with the current word
                if(!visited[x] && wordlist[x].length()==temp.length() && isOk(temp,wordlist[x])){ 
                    visited[x]=true; //we placed this word;
                    //place the word on the board (put)
                    fillin(board,wordlist[x],i,j,'-'); //'-' indicating the word to be placed horizontally
                    //go place the other words (recurse)
                    fill(i,board,wordlist,visited,wordsleft-1); //move to next idx and one word is placed so subtract 
                    //if we succeed in the current iteration then there is no need to do anything ,just return
                    if(success) return; 
                    //okay you are here in this line means placing the word was a wrong move so what if 
                    //we didnt took this wrong step in the first place i.e, placing this word(which was a wrong move)
                    //so we undo the mistake by returning the board by replacing the words with the intial temp value
                    fillin(board,temp,i,j,'-'); //instead of placing the word we place the original values(undo)
                    visited[x]=false; //we didnt place this word cause we undoed it
                }
            }
        }
        //if we found a vertical slot ,same as horizontal
        else if(found==1){
            String temp="";
            for(int x=i;x<10 && board[x][j]!='+';x++){ //change 
                temp+=board[x][j];//change 
            }
            for(int x=0;x<wordlist.length;x++){
                if(!visited[x] && wordlist[x].length()==temp.length() && isOk(temp,wordlist[x])){ 
                    visited[x]=true;
                    fillin(board,wordlist[x],i,j,'|'); //'|' indicating the word to be placed vertically
                    //see both time we are incrementing j so that the for loop proceeds
                    fill(i,board,wordlist,visited,wordsleft-1); 
                    if(success) return; 
                    fillin(board,temp,i,j,'|');
                    visited[x]=false; 
                }
            }
        }
    }
    public static List<String> crosswordPuzzle(List<String> crossword, String words) {
    // Write your code here
        //lets create a board of array , instead of list(seriously who uses list for building a board(fk hacker rank))
        char[][] board=new char[10][10]; //they told that the board is 10x10 in the question
        for(int i=0;i<10;i++){
            for(int j=0;j<10;j++){
                board[i][j]=crossword.get(i).charAt(j); //its a list of strings dude not list of list 
            }
        }
        //the string word has a delimiter ";" for each word,so we have to extract the list of words from this string
        //eg:ICELAND;MEXICO;PANAMA;ALMATY
        String[] wordlist=words.split(";"); 
        boolean[] visited=new boolean[wordlist.length]; //to keep track of the words placed in the board
        fill(0,board,wordlist,visited,wordlist.length); //fill(how many rows processed,res,wordlist,words left to be placed) // dont try to add column no too cause every other row will start from that column and we dont want that
        //now the board contains the answer,now lets convert it to List<String> to return
        List<String> res=new ArrayList<>(); //our answer board ,yeah they really asked for a list for an answer(fk them)
        for(int i=0;i<10;i++){
            String temp="";
            for(int j=0;j<10;j++){
                temp+=board[i][j];
            }
            res.add(temp); //adding each row to the res
        }
        return res;
    }
}
