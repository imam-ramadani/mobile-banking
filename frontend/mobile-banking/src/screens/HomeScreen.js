import React, { useEffect, useState } from "react";
import { View, Text } from "react-native";
import API from "../services/api";
import { getToken } from "../storage/authStorage";

export default function HomeScreen() {
  const [balance, setBalance] = useState(0);

  useEffect(() => {
    fetchBalance();
  }, []);

  const fetchBalance = async () => {
    const token = await getToken();

    const res = await API.get("/api/balance/imam", {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    });

    setBalance(res.data);
  };

  return (
    <View style={{ padding: 20 }}>
      <Text>Balance:</Text>
      <Text>{balance}</Text>
    </View>
  );
}