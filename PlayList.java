class PlayList {

    String songNames[] = new String[15];
    int index;

    public boolean addSongName(String songName){

        boolean isSongAdded = false;

        if(songName != null && !songName.isEmpty()){
            songNames[index] = songName;
            index++;
            isSongAdded = true;
        } else {
            System.out.println("Provide valid songName!!");
        }

        return isSongAdded;
    }

    public void getSongNameDetails(){

        for(String songName : songNames){
            System.out.println("Song names are : " + songName);
        }
    }
}