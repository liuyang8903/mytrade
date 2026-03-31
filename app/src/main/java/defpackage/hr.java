package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class hr {
    public a a;
    public Object b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        UPDATES_SUCCESS,
        SHOW_SAVE_BUTTON,
        ERROR_INVITE_LINK_DUPLICATE,
        ERROR_WRONG_INVITE_LINK,
        ERROR_TITLE_EMPTY,
        ERROR_UNKNOWN
    }

    private hr(a aVar) {
        this.a = aVar;
    }

    public static hr a(a aVar) {
        return new hr(aVar);
    }

    public static hr b(a aVar, Object obj) {
        return new hr(aVar, obj);
    }

    private hr(a aVar, Object obj) {
        this.a = aVar;
        this.b = obj;
    }
}
