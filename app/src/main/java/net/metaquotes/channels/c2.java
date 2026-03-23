package net.metaquotes.channels;

import defpackage.al;
import defpackage.sa0;
import defpackage.v11;
import java.security.MessageDigest;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c2 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final byte[] a() {
            byte[] bytes = String.valueOf(UUID.randomUUID()).getBytes(al.b);
            v11.d(bytes, "getBytes(...)");
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
            v11.d(digest, "digest(...)");
            return digest;
        }

        private a() {
        }
    }
}
