package net.metaquotes.channels;

import defpackage.i82;
import defpackage.n11;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PushMessage implements n11 {
    public static final int VIBRATION_ALWAYS = 2;
    public static final int VIBRATION_NEVER = 0;
    public static final int VIBRATION_SILENT = 1;
    private final String author;
    private final String category;
    public final long id;
    private final boolean isNew;
    public final String payload;
    private final List<MessageTag> tags;
    private final long time;

    public PushMessage(long j, String str, String str2, String str3, long j2, boolean z, MessageTag[] messageTagArr) {
        this.id = j;
        this.category = str;
        this.author = str2;
        this.payload = str3;
        this.time = j2;
        this.isNew = z;
        if (messageTagArr == null) {
            this.tags = new ArrayList();
        } else {
            this.tags = Arrays.asList(messageTagArr);
        }
    }

    public String getAuthor() {
        return this.author;
    }

    public String getCategory() {
        return this.category;
    }

    public String getGroup() {
        if (i82.e(this.category)) {
            return this.category;
        }
        return this.author + "_" + this.category;
    }

    @Override // defpackage.n11
    public long getId() {
        return this.id;
    }

    public String getPayload() {
        return this.payload;
    }

    public List<MessageTag> getTags() {
        return this.tags;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isNew() {
        return this.isNew;
    }
}
