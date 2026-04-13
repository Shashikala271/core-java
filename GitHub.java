class Github{

Repository repo = new Repository();

int githubId;


Github(){
}

Github(int githubId,Repository repo){
this.githubId=githubId;
this.repo=repo;
}

public boolean createRepo(int githubId, Repository repo){

boolean isRepoCreated=false;
boolean isRepoIdValid=false;
boolean isRepoNameValid=false;
boolean isProfileNameValid=false;

this.repo=repo;


if(repo.repoId>0){
isRepoIdValid=true;
}
if(repo.repoName!=null&&!repo.repoName.isEmpty()){
isRepoNameValid=true;

}

if(repo.profileName!=null&&!repo.profileName.isEmpty()){
isProfileNameValid=true;
}

isRepoCreated=true;

return isRepoCreated;

}
public void getDetails(){

System.out.println("Repository Id : "+this.repo.repoId);
System.out.println("Repository name : "+this.repo.repoName);
System.out.println("Profile name : "+this.repo.profileName);

}
}