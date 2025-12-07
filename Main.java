/*
Alexander D
June.1.2021
[REDACTED]
[REDACTED]

This program takes a user inputted list of values and utilizes a Hoares Partition Quicksort Algorith to arrange it
from lowest value to highest. The algorith itself went through 5 iterations before being fully functional. V1.0-1.3
have been archived for referance.
*/
import java.util.Scanner;
class Main{
  	public static void main(String[] args){
    	Scanner userInput = new Scanner(System.in);
		System.out.println("Welcome to the Hoare Partition Quicksort Algorithm!"
		 + "\nPlease input the amount of numbers you would like to sort:"
		);
		int[] data = new int[userInput.nextInt()];
		for(int i = 0; i < data.length; i += 1){
			System.out.println("Please input a number:");
			data[i] = userInput.nextInt();
		}
		System.out.println("Here is your unsorted list:");
		print(data);
		System.out.println("");
		quickSort(data, 0, data.length - 1);
		System.out.println("And here is your sorted list!");
		print(data);
		userInput.close();
	}
	public static void quickSort(int[] data){//The test required this function. The program itself does not use it.
		quickSort(data, 0, data.length - 1);
	}
	public static void quickSort(int[] data, int start, int end){
		if(start < end){
			int split = hoarePartition(data, start, end);
			quickSort(data, start, split);
			quickSort(data, split + 1, end);
		}
	}
	public static int hoarePartition(int[] data, int start, int end){
	/*
	V1.0 of my HPQA. If it's met with duplicate values or pivot swaps, it always breaks.
		int pivot = (start + end) / 2;
		int leftWall = start;
		int rightWall = end;
		while(true){
			if(leftWall >= rightWall){
				return rightWall;
			}
			else if(data[leftWall] > data[rightWall]){
				int temp = data[leftWall];
				data[leftWall] = data[rightWall];
				data[rightWall] = temp;
				print(data);
			}
			else if(data[leftWall] < data[pivot]){
				leftWall += 1;
			}
			else if(data[rightWall] > data[pivot]){
				rightWall -= 1;
			}
		}
	*/
	/*
	V1.1: Changed to a while loop approach for shifting the walls.
	Malfunctions upon finding duplicate values, breaks with pivot swaps.
		int pivot = (start + end) / 2;
		int leftWall = start;
		int rightWall = end;
		while(true){
			while(data[leftWall] < data[pivot]){
				leftWall += 1;
			}
			while(data[rightWall] > data[pivot]){
				rightWall -= 1;
			}
			if(leftWall > rightWall){
				return rightWall;
			}
			else if(data[leftWall] > data[rightWall]){
				int temp = data[leftWall];
				data[leftWall] = data[rightWall];
				data[rightWall] = temp;
				print(data);
			}
		}
	*/
	/*
	V1.2: Reverted to if statement approach and changed pivot value from a pointer to storing the actual value.
	Runs more consistantly than V1.0, but still breaks upon duplicate values or pivot swaps.
		int pivot = data[(start + end) / 2];
		int leftWall = start;
		int rightWall = end;
		while(true){
			if(leftWall >= rightWall){
				return rightWall;
			}
			else if(data[leftWall] > data[rightWall]){
				int temp = data[leftWall];
				data[leftWall] = data[rightWall];
				data[rightWall] = temp;
				print(data);
			}
			else if(data[leftWall] < pivot){
				leftWall += 1;
			}
			else if(data[rightWall] > pivot){
				rightWall -= 1;
			}
		}
	*/
	/*
	V1.3: Went back to the while loop approach, changed pivot value from a pointer to storing the actual value.
	Still breaks upon pivot swaps, 
		int pivot = data[(start + end) / 2];
		int leftWall = start;
		int rightWall = end;
		while(true){
			while(data[leftWall] < pivot){
				leftWall += 1;
			}
			while(data[rightWall] > pivot){
				rightWall -= 1;
			}
			if(leftWall > rightWall){
				return rightWall;
			}
			else if(data[leftWall] > data[rightWall]){
				int temp = data[leftWall];
				data[leftWall] = data[rightWall];
				data[rightWall] = temp;
				print(data);
			}
		}
	*/
	/*
	V1.4: Changed wall shifts to do while loops, changed the wall initalization accordingly, adjusted a few operators.
	Fully operational.
	*/
		int pivot = data[(start + end) / 2];
		int leftWall = start - 1;
		int rightWall = end + 1;
		while(true){
			do{
				leftWall += 1;
			}while(data[leftWall] < pivot);
			do{
				rightWall -= 1;
			}while(data[rightWall] > pivot);
			if(leftWall >= rightWall){
				return rightWall;
			}
			else if(data[leftWall] >= data[rightWall]){
				int temp = data[leftWall];
				data[leftWall] = data[rightWall];
				data[rightWall] = temp;
				print(data);
			}
		}
	}
	public static void print(int[] data){
		for(int i = 0; i < data.length; i += 1){
			System.out.print(data[i] + " ");
		}
		System.out.println("");
	}
}
