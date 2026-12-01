package loreclub.app;

import loreclub.app.usuario.Perfil;

import java.util.HashMap;
import java.util.Map;

// Simula o banco de dados de perfis
public class BD {
    private static Map<Integer, Perfil> perfis = new HashMap<>();

    public static Perfil getPerfil(Integer id) {
        return perfis.get(id);
    }

    public static void addPerfil(Perfil perfil) {
        perfis.put(perfil.getId(), perfil);
    }
}
