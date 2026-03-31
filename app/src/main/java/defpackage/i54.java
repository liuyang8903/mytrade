package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class i54 {
    public static c54 a(c54 c54Var) {
        return !(c54Var instanceof f54) ? c54Var instanceof d54 ? c54Var : c54Var instanceof Serializable ? new d54(c54Var) : new f54(c54Var) : c54Var;
    }

    public static c54 b(Object obj) {
        return new g54(obj);
    }
}
