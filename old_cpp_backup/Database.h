#ifndef DATABASE_H
#define DATABASE_H

class Database : Resource {

private:
	DatabaseEngine engine;
	int storageGB;
	int maxConnections;

public:
	void backup();

	void restore();

	void provisionComplete();

	void query();

	void complete();

	void deleteDatabase();

	void deleteComplete();

	void canBackup();

	void backupComplete();

	void modifyToHistory();
};

#endif
