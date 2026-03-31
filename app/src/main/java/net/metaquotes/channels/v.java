package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class v {
    public a a;
    public Object b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
