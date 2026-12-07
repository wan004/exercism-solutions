
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return new int[] { 0, 2, 5, 3, 7, 8, 4 };
    }

    public int getToday() {
        return this.birdsPerDay[birdsPerDay.length-1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length -1] = birdsPerDay[birdsPerDay.length -1]+=1;
        
        
    }

    public boolean hasDayWithoutBirds() {

        for(int bird: birdsPerDay){
            if (bird == 0){
                return true;
            }
        }
        return false;
        
    }

    public int getCountForFirstDays(int numberOfDays) {
        int limit = Math.min(numberOfDays, birdsPerDay.length);
        int count = 0;
        for(int i=0; i<limit; i++){
            count+=birdsPerDay[i];
        }

        return count;
    }

    public int getBusyDays() {
        int busyDays = 0;
        for(int x: birdsPerDay){
            if(x>=5){
                busyDays+=1;
            }
        }

        return busyDays;
        
    }
}
