#ifndef USER_H
#define USER_H

class User {

private:
	string userId;
	string email;

public:
	void createResource();

	Resource listResources();
};

#endif
