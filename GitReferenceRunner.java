class GitReferenceRunner{
public static void main(String[] info){

Github  git = new Github();

Repository repo= new Repository();

git.repo=repo;


repo.repoId=4;
repo.repoName="Project";
repo.profileName="Shashi";

git.getDetails();	

}

}