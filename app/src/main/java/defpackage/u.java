package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u {
    public static final Void a(w81 w81Var, w81 w81Var2) {
        k61.e(w81Var, "subClass");
        k61.e(w81Var2, "baseClass");
        String b = w81Var.b();
        if (b == null) {
            b = String.valueOf(w81Var);
        }
        b(b, w81Var2);
        throw new r91();
    }

    public static final Void b(String str, w81 w81Var) {
        String str2;
        k61.e(w81Var, "baseClass");
        String str3 = "in the polymorphic scope of '" + w81Var.b() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + str3 + '.';
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + str3 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + w81Var.b() + "' has to be sealed and '@Serializable'.";
        }
        throw new sn2(str2);
    }
}
