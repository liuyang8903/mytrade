package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatDialogItem implements DialogItem {
    private final long id;
    private final String title;

    public ChatDialogItem(long j, String str) {
        this.id = j;
        this.title = str;
    }

    public long getId() {
        return this.id;
    }

    @Override // net.metaquotes.channels.DialogItem
    public String getTitle() {
        return this.title;
    }
}
