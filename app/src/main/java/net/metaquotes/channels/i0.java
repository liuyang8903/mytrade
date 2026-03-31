package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class i0 {
    public a a;
    public Object b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        UPDATE_DIALOG_AVATAR,
        UPDATE_DIALOG_USER,
        UPDATE_UNREAD_DIALOG,
        UPDATE_UNREAD_PUSH_DIALOG,
        UPDATE_TOOLBAR,
        STATE_OLD_CLIENT,
        STATE_UNREGISTERED,
        STATE_REGISTERED,
        STATE_NEED_LOGIN,
        UNSUBSCRIBE_ERROR,
        UNSUBSCRIBE_SUCCESS,
        SUBSCRIBE_SUCCESS
    }

    private i0(a aVar) {
        this.a = aVar;
    }

    public static i0 a(a aVar) {
        return new i0(aVar);
    }

    public static i0 b(a aVar, Object obj) {
        return new i0(aVar, obj);
    }

    private i0(a aVar, Object obj) {
        this.a = aVar;
        this.b = obj;
    }
}
