class GitMethodRunner{
public static void main(String[] info){


Repository repo= new Repository();

Github  git = new Github();

git.createRepo(56,repo);

repo.repoId=4;
repo.repoName="Project";
repo.profileName="Shashi";

git.getDetails();	

}

}