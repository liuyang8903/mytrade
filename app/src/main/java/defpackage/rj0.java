package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class rj0 {
    public String a(String str) {
        int indexOf;
        return (str == null || (indexOf = str.indexOf("@")) <= 0) ? str : str.substring(0, indexOf);
    }
}
