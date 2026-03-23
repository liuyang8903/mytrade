package net.metaquotes.channels;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class w0 {
    public a a;
    public Object b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        UPDATE_MESSAGES,
        UPDATE_TOOLBAR,
        UPDATE_SUBSCRIBE_STATE,
        UPDATE_CONTROL_STATE,
        MESSAGE_DELETE,
        CHAT_DELETE,
        FILE_UPLOAD_ERROR,
        LOADING,
        MESSAGE_SEEN,
        ENRICH_IMAGE,
        CHAT_USER,
        ATTACHMENT
    }

    private w0(a aVar) {
        this.a = aVar;
    }

    public static w0 a(a aVar) {
        return new w0(aVar);
    }

    public static w0 b(a aVar, Object obj) {
        return new w0(aVar, obj);
    }

    private w0(a aVar, Object obj) {
        this.a = aVar;
        this.b = obj;
    }
}
