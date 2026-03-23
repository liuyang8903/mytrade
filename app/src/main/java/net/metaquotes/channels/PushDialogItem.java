package net.metaquotes.channels;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
