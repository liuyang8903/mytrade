package net.metaquotes.channels;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class i0 {
    public a a;
    public Object b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
