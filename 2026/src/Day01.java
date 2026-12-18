void main() {
    File file = new File("");
    try(Scanner sc = new Scanner(file)){
        Map<Integer, Integer> counter = new HashMap<>();
        while(sc.hasNextLine()){
            int data = Integer.parseInt((sc.nextLine()));
            if(counter.containsKey(data)){
                counter.put(data, counter.get(data) + 1);
            }
            else{
                counter.put(data, 1);
            }
        }
        int result;
        /*
        Part 1 of the challenge requires it to be in descending order
        and Part 2 in ascending so for part 2 you can just remove reversed
         */
        result = counter.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (a,b) -> a*b);
        System.out.println("The final result is: " + result);

    }
    catch (FileNotFoundException e){
        IO.println(e);
    }
}
