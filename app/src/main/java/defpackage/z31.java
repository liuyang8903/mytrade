package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class z31 {
    public static final Class a(c41 c41Var) {
        v11.e(c41Var, "<this>");
        Class d = ((f00) c41Var).d();
        v11.c(d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return d;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class b(c41 c41Var) {
        v11.e(c41Var, "<this>");
        Class d = ((f00) c41Var).d();
        if (!d.isPrimitive()) {
            v11.c(d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return d;
        }
        String name = d.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    d = Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    d = Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    d = Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    d = Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    d = Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    d = Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    d = Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    d = Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    d = Short.class;
                    break;
                }
                break;
        }
        v11.c(d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return d;
    }

    public static final c41 c(Class cls) {
        v11.e(cls, "<this>");
        return s32.b(cls);
    }
}
