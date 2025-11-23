package driver;
import java.util.LinkedList;
import java.util.Stack; 
import java.util.Queue;

public class Main 
{
	public static void main(String[] args) 
	{
		System.out.println("hello");
		ShuntingYard("(3 + 4) * 2 / (7 - 6)");
		ShuntingYard("2 / (9 + 2) * (6 + 1)");
		ShuntingYard("(3 - 2) + 4 * 8 / (9 - 5)");
	}
	
	public static void ShuntingYard(String s)
	{
		System.out.println("Input: " + s);
		Stack<Character> stack = new Stack<Character>();
		Queue<Character> queue = new LinkedList<Character>();
		for(int i = 0; i < s.length(); i++)
		{
			Character item = s.charAt(i); 
			if(item == ' ')
			{
				continue; 
			}
			else if(Character.isDigit(item))
			{
				queue.add(item); 
			}
			else if(isAnOperator(item))
			{
				if(!stack.isEmpty() && (stack.peek() == '*' || stack.peek() == '/'))
				{
					while(!stack.isEmpty() && (stack.peek() == '*' || stack.peek() == '/'))
					{
						queue.add(stack.pop());
					}
				}
				stack.push(item); 
			}
			else if(item == '(')
			{
				stack.push(item);
			}
			else if(item == ')')
			{
				while(stack.peek() != '(')
				{
					queue.add(stack.pop());
				}
				stack.pop(); 
			}
		}
		while(!stack.isEmpty())
		{
			queue.add(stack.pop());
		}
		System.out.println("Output: " + queue); 
		System.out.println("Answer: " + evaluate(queue));
	}
	
	public static boolean isAnOperator(char c)
	{
		String map = "+-*/^";
		for(int i = 0; i < map.length(); i++)
		{
			if(c == map.charAt(i))
			{
				return true;
			}
		}
		return false; 
	}
	
	public static double evaluate(Queue<Character> queue)
	{
		double answer = 0.0; 
		Stack<Double> stack = new Stack<Double>();
		while(!queue.isEmpty())
		{
			char item = queue.poll();
			if(Character.isDigit(item))
			{
				stack.push((double)(item - '0'));
			}
			if(isAnOperator(item))
			{
				double b = stack.pop(); 
				double a = stack.pop(); 
				if(item == '+')
				{
					stack.push(a + b);
				}
				else if(item == '-')
				{
					stack.push(a - b);
				}
				else if(item == '*')
				{
					stack.push(a * b);
				}
				else if(item == '/')
				{
					stack.push(a / b);
				}
			}
		}
		answer = stack.pop();
		return answer; 
	}
}
