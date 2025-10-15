import { useNavigate } from "react-router-dom";
import { useAuth, Role } from "./AuthContext";

export default function Login() {
    const { login } = useAuth();
    const navigate = useNavigate();

    const handleLogin = async () => {
        // Exemplo de resposta do backend
        const userFromBackend = {
            id: "1",
            name: "Cleverson",
            role: "admin" as Role
        };
        login(userFromBackend);

        // Redireciona para a área correta
        if (userFromBackend.role === "admin") navigate("/admin");
        else navigate("/user");
    };

    return (
        <div>
            <h1>Login</h1>
            <button onClick={handleLogin}>Entrar</button>
        </div>
    );
}
