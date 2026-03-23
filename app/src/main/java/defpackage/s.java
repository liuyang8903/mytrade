package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class s {
    public static final Void a(c41 c41Var, c41 c41Var2) {
        v11.e(c41Var, "subClass");
        v11.e(c41Var2, "baseClass");
        String b = c41Var.b();
        if (b == null) {
            b = String.valueOf(c41Var);
        }
        b(b, c41Var2);
        throw new u41();
    }

    public static final Void b(String str, c41 c41Var) {
        String str2;
        v11.e(c41Var, "baseClass");
        String str3 = "in the polymorphic scope of '" + c41Var.b() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + str3 + '.';
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + str3 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + c41Var.b() + "' has to be sealed and '@Serializable'.";
        }
        throw new rc2(str2);
    }
}
