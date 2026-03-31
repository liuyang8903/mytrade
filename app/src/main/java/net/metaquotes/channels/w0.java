package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class w0 {
    public a a;
    public Object b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
