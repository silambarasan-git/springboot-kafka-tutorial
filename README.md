How to run kafka in local

bin\windows\kafka-console-consumer.bat --topic demoTopics --from-beginning --zookeeper localhost:2181
1.download kafka extract 

C:\kafka\logs
2.download java 17
3.edit config files
config\kraft\server.properties
log.dirs=C:\kafka\logs

also in reconfig-server.properties needs to change
log.dirs=C:\kafka\logs

4.generate uuid
C:\kafka\bin\windows>kafka-storage.bat random-uuid
PtRwgLGNSuOLl2FS1if-Dg

5. run the formatting commad:

kafka-storage.bat format -t PtRwgLGNSuOLl2FS1if-Dg -c C:\kafka\config\kraft\server.properties
bin/windows/kafka-storage.bat format --standalone -t PtRwgLGNSuOLl2FS1if-Dg -c config/kraft/server.properties
6.run kafka server 
bin/windows/kafka-server-start.bat config/kraft/server.properties
bin/kafka-server-start.sh config/kraft/server.properties

check the topic messages
bin/kafka-console-consumer.sh --topic demoTopics --from-beginning --bootstrap-server localhost:9092
bin/windows/kafka-console-consumer.bat --topic demoTopics --from-beginning --bootstrap-server localhost:9092// windows shell
