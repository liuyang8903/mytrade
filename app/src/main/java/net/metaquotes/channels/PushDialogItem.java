package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PushDialogItem implements DialogItem {
    private final String category;
    private final String group;
    private final LastMessage lastMessage;
    private final String title;

    public PushDialogItem(String str, String str2, String str3, LastMessage lastMessage) {
        this.title = str;
        this.group = str2;
        this.category = str3;
        this.lastMessage = lastMessage;
    }

    public String getCategory() {
        return this.category;
    }

    public String getGroup() {
        return this.group;
    }

    public LastMessage getLastMessage() {
        return this.lastMessage;
    }

    @Override // net.metaquotes.channels.DialogItem
    public String getTitle() {
        return this.title;
    }
}
