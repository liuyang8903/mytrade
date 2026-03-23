package net.metaquotes.channels;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class v {
    public a a;
    public Object b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        LOADING,
        USERS_LOADED,
        USERS_CHANGED,
        USERS_TO_ADD_COUNT_CHANGED,
        SEARCH_USERS_LOADED,
        INVITE_TO_GROUP_FAIL,
        INVITE_TO_CHANNEL_FAIL,
        INVITE_FAIL_BANNED,
        ACCESS_SET_BANNED,
        CREATE_CHAT_BANNED
    }

    private v(a aVar) {
        this.a = aVar;
    }

    public static v a(a aVar) {
        return new v(aVar);
    }

    public static v b(a aVar, Object obj) {
        return new v(aVar, obj);
    }

    private v(a aVar, Object obj) {
        this.a = aVar;
        this.b = obj;
    }
}
