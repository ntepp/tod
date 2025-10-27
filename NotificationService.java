@Service
public class NotificationService {

    private final UserGroupService userGroupService;  // nouveau service pour récupérer les membres des groupes
    private final NotificationPublisher publisher;    // abstraction pour envoyer la notification (queue, websocket...)

    public NotificationService(UserGroupService userGroupService, NotificationPublisher publisher) {
        this.userGroupService = userGroupService;
        this.publisher = publisher;
    }

    public void sendNotification(Order order, NotificationRule rule) {
        List<String> targetGroups = rule.getGroups();
        for (String group : targetGroups) {
            List<User> users = userGroupService.getUsersByGroup(group);
            for (User user : users) {
                Notification notif = new Notification(order.getId(), rule.getMessage(), group, user);
                publisher.publish(notif);
            }
        }
    }
}
