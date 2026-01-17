package com.codefilms.notification;

import java.util.concurrent.ExecutorService;

public interface NotificationService {
	
	NotificationService send(DataPayload data);

}
