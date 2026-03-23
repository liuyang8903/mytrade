package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class pq {
    public a a;
    public Object b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        UPDATES_SUCCESS,
        SHOW_SAVE_BUTTON,
        ERROR_INVITE_LINK_DUPLICATE,
        ERROR_WRONG_INVITE_LINK,
        ERROR_TITLE_EMPTY,
        ERROR_UNKNOWN
    }

    private pq(a aVar) {
        this.a = aVar;
    }

    public static pq a(a aVar) {
        return new pq(aVar);
    }

    public static pq b(a aVar, Object obj) {
        return new pq(aVar, obj);
    }

    private pq(a aVar, Object obj) {
        this.a = aVar;
        this.b = obj;
    }
}
