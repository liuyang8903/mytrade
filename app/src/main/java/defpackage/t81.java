package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class t81 {
    public static final Class a(w81 w81Var) {
        k61.e(w81Var, "<this>");
        Class d = ((y00) w81Var).d();
        k61.c(d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return d;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class b(w81 w81Var) {
        k61.e(w81Var, "<this>");
        Class d = ((y00) w81Var).d();
        if (!d.isPrimitive()) {
            k61.c(d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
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
        k61.c(d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return d;
    }

    public static final w81 c(Class cls) {
        k61.e(cls, "<this>");
        return kd2.b(cls);
    }
}
