class ParkingSystem {

    int[] parkingSize;
    public ParkingSystem(int big, int medium, int small) {
        parkingSize = new int[3];
        parkingSize[0] = big;
        parkingSize[1] = medium;
        parkingSize[2] = small;
    }
    
    public boolean addCar(int carType) {
        if(parkingSize[carType-1]>0){
            parkingSize[carType-1]--;
            return true;
        }
        return false;
    }
}