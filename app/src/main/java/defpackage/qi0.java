package defpackage;

import java.util.Arrays;
import java.util.Objects;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class qi0 extends ChatUser {
    private int a;
    private a b;
    private int c;
    private int[] d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        ADMIN,
        MODERATOR,
        WRITER,
        READER
    }

    public qi0() {
        super(0L, "", "", "", 0L);
        this.a = 2;
    }

    public int[] a() {
        return this.d;
    }

    public a b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.a;
    }

    public void e(int[] iArr) {
        this.d = iArr;
    }

    @Override // net.metaquotes.channels.ChatUser
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            qi0 qi0Var = (qi0) obj;
            if (Objects.equals(this.avatar, qi0Var.avatar) && Long.valueOf(this.id).equals(Long.valueOf(qi0Var.id)) && Objects.equals(this.login, qi0Var.login) && Objects.equals(this.name, qi0Var.name) && Objects.equals(this.b, qi0Var.b) && Arrays.equals(this.d, qi0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public void f(a aVar) {
        this.b = aVar;
    }

    public void g(int i) {
        this.c = i;
    }

    public void h(int i) {
        this.a = i;
    }

    @Override // net.metaquotes.channels.ChatUser
    public int hashCode() {
        return Objects.hash(this.avatar, Long.valueOf(this.id), this.login, this.name, this.b, Integer.valueOf(Arrays.hashCode(this.d)));
    }

    public String toString() {
        return "EntityChatUser{id=" + this.id + ", name='" + this.name + "', viewType=" + this.a + ", role=" + this.b + ", usersCount=" + this.c + ", permissions=" + Arrays.toString(this.d) + '}';
    }

    public qi0(ChatUser chatUser) {
        super(chatUser.id, chatUser.login, chatUser.name, chatUser.avatar, chatUser.flags);
        this.a = 2;
    }
}
