package net.metaquotes.channels;

import defpackage.k61;
import defpackage.qc0;
import defpackage.sl;
import java.security.MessageDigest;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class d2 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final byte[] a() {
            byte[] bytes = String.valueOf(UUID.randomUUID()).getBytes(sl.b);
            k61.d(bytes, "getBytes(...)");
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
            k61.d(digest, "digest(...)");
            return digest;
        }

        private a() {
        }
    }
}
