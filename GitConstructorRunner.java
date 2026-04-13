class GitConstructorRunner{
public static void main(String[] info){


Repository repo= new Repository();

Github  git = new Github(3,repo);



repo.repoId=4;
repo.repoName="Project";
repo.profileName="Shashi";

git.getDetails();	

}

}